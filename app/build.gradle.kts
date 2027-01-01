import java.util.zip.ZipEntry
import java.util.zip.ZipFile
import java.util.zip.ZipOutputStream
import org.gradle.api.attributes.java.TargetJvmEnvironment

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.plugin.compose")
    id("com.google.devtools.ksp")
}

// GeckoView 内核版本：单一来源。依赖坐标与 BuildConfig 都从这里取值，
// 避免升级内核时漏改某一处、导致 UA 声称的版本与实际内核不一致。
val geckoViewVersion = "162.0.20261218144139"
// 仅保留主版本号（如 "160.0"），供 UA 生成使用
val geckoViewMajorVersion = geckoViewVersion.split('.').take(2).joinToString(".")

// Mirror酱 CDK：同样不写入源码。密钥一旦进仓库，任何人克隆即得，
// 官方文档也明确要求避免 CDK 泄漏。CI 用 Secrets 注入，本地可用 gradle.properties。
// 缺失不阻断构建：不带 CDK 仍能检查更新（只是少一项来源）。
val mirrorChyanCdk: String = (System.getenv("MIRRORCHYAN_CDK")
    ?: project.findProperty("mirrorchyan.cdk")?.toString()
    ?: "").trim()

// Mirror酱资源 ID：与 CDK 同级保密，同样由 secret 注入。
// 为空时 MirrorChyan.isAvailable 为 false，相关入口不展示且不发请求。
val mirrorChyanRid: String = (System.getenv("MIRRORCHYAN_RID")
    ?: project.findProperty("mirrorchyan.rid")?.toString()
    ?: "").trim()

// 赞助名单使用公开 HTTPS 地址；爱发电凭证只保留在服务端。
// 爱发电开放接口凭证：user_id 与 API Token 用于查询赞助者名单，不写入源码。
// CI 用仓库 Secrets（AFDIAN_USER_ID / AFDIAN_TOKEN），本地可写进 ~/.gradle/gradle.properties。
// 缺失时 AfdianSponsor.isAvailable 为 false，面板提示未配置，不发请求也不会崩。
val afdianUserId: String = (System.getenv("AFDIAN_USER_ID")
    ?: project.findProperty("afdian.userId")?.toString()
    ?: "").trim()
val afdianToken: String = (System.getenv("AFDIAN_TOKEN")
    ?: project.findProperty("afdian.token")?.toString()
    ?: "").trim()

android {
    namespace = "com.zex.zexbrowse"
    androidResources {
        // Keep the default exclusions except <dir>_* so GeckoView can read Dark Reader's _locales.
        ignoreAssetsPattern = "!.svn:!.git:!.ds_store:!*.scc:.*:!CVS:!thumbs.db:!picasa.ini:!*~"
    }
    // GeckoView 160 的 AAR 元数据要求 compileSdk 37.2（Compose 1.13 要求 37.1，取更高者）。
    // 带 minor 的 API 级别必须用块语法；sdkmanager 包名为 platforms;android-37.2
    compileSdk {
        version = release(37) {
            minorApiLevel = 2
        }
    }

    defaultConfig {
        applicationId = "com.zex.zexbrowse"
        minSdk = 34
        targetSdk = 37
        versionCode = 150
        versionName = "27.0.0"
        ndk { abiFilters += "arm64-v8a" }

        // GeckoView 内核主版本号（如 "160.0"），供 UA 生成与兜底使用
        buildConfigField("String", "GECKOVIEW_VERSION", "\"$geckoViewMajorVersion\"")

        // Mirror酱 CDK：只作为构建期注入的字符串，不入库、不打印。
        // 为空时应用退化为「仅用它检查版本号」，不影响从 GitHub 下载。
        val escapedCdk = mirrorChyanCdk.replace("\\", "\\\\").replace("\"", "\\\"")
        buildConfigField("String", "MIRRORCHYAN_CDK", "\"$escapedCdk\"")

        // Mirror酱资源 ID：与 CDK 同级保密，为空时相关功能整体不激活
        val escapedRid = mirrorChyanRid.replace("\\", "\\\\").replace("\"", "\\\"")
        buildConfigField("String", "MIRRORCHYAN_RID", "\"$escapedRid\"")

        // 爱发电凭证：为空时赞助者面板提示未配置
        val escapedAfdianUser = afdianUserId.replace("\\", "\\\\").replace("\"", "\\\"")
        buildConfigField("String", "AFDIAN_USER_ID", "\"$escapedAfdianUser\"")
        val escapedAfdianToken = afdianToken.replace("\\", "\\\\").replace("\"", "\\\"")
        buildConfigField("String", "AFDIAN_TOKEN", "\"$escapedAfdianToken\"")
    }

    splits {
        abi { isEnable = false }
    }

    signingConfigs {
        val storeFilePath = System.getenv("ANDROID_KEYSTORE_PATH")
        if (storeFilePath != null) {
            create("release") {
                storeFile = file(storeFilePath)
                storePassword = System.getenv("ANDROID_KEYSTORE_PASSWORD")
                keyAlias = System.getenv("ANDROID_KEY_ALIAS")
                keyPassword = System.getenv("ANDROID_KEY_PASSWORD")
            }
        }
    }
    buildTypes {
        debug { applicationIdSuffix = ".debug"; versionNameSuffix = "-debug" }
        release {
            // R8 压缩/混淆 + 资源收缩：去掉未使用的 Material 图标与库代码，显著减小 APK
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            signingConfig = signingConfigs.findByName("release")
        }
    }
    packaging {
        // 压缩打包 .so（GeckoView 的 libxul 未压缩时体积很大），APK 体积大幅下降
        jniLibs { useLegacyPackaging = true }
        resources {
            excludes += setOf(
                "META-INF/DEPENDENCIES",
                "META-INF/LICENSE",
                "META-INF/LICENSE.txt",
                "META-INF/NOTICE",
                "META-INF/NOTICE.txt",
                "META-INF/AL2.0",
                "META-INF/LGPL2.1"
            )
        }
    }
    androidResources {
        // 仅保留应用实际使用的语言，去掉依赖库里的其他语言资源
        localeFilters += listOf("en", "zh", "zh-rCN", "zh-rTW")
    }
    lint {
        // 输出 SARIF 报告供 reviewdog 解析（见 .github/workflows/reviewdog.yml）
        sarifReport = true
        sarifOutput = layout.buildDirectory.file("reports/lint-results-debug.sarif").get().asFile
    }
    buildFeatures { compose = true; buildConfig = true }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
}

kotlin {
    compilerOptions { jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17 }
}

// bundletool 的 jar 内嵌了 .dex 资源，R8 会拒绝同时包含 DEX 与 Java 字节码的归档。
// 构建前复制一份剔除 .dex 的 jar，再作为依赖交给编译与 R8。
val bundletoolOriginal = configurations.detachedConfiguration(
    dependencies.create("com.android.tools.build:bundletool:1.18.3") { isTransitive = false }
)
val strippedBundletoolJar = layout.buildDirectory.file("generated/bundletool/bundletool-nodex.jar")
val stripBundletoolJar = tasks.register("stripBundletoolJar") {
    val inputConfig = bundletoolOriginal
    val outputFile = strippedBundletoolJar
    inputs.files(inputConfig)
    outputs.file(outputFile)
    doLast {
        val input = inputConfig.singleFile
        val output = outputFile.get().asFile
        output.parentFile.mkdirs()
        ZipFile(input).use { zin ->
            ZipOutputStream(output.outputStream()).use { zout ->
                for (entry in zin.entries()) {
                    if (entry.isDirectory || entry.name.endsWith(".dex", ignoreCase = true)) continue
                    zout.putNextEntry(ZipEntry(entry.name))
                    zin.getInputStream(entry).use { it.copyTo(zout) }
                    zout.closeEntry()
                }
            }
        }
    }
}

configurations.configureEach {
    resolutionStrategy {
        force(
            "org.jetbrains.kotlin:kotlin-stdlib:2.4.10",
            "org.jetbrains.kotlin:kotlin-stdlib-common:2.4.10",
            "org.jetbrains.kotlin:kotlin-stdlib-jdk7:2.4.10",
            "org.jetbrains.kotlin:kotlin-stdlib-jdk8:2.4.10",
            "org.jetbrains.kotlinx:kotlinx-coroutines-core:1.11.0",
            "org.jetbrains.kotlinx:kotlinx-coroutines-core-jvm:1.11.0",
            "org.jetbrains.kotlinx:kotlinx-coroutines-android:1.11.0"
        )
    }
}

dependencies {
    implementation(platform("androidx.compose:compose-bom:2026.12.00"))
    // core-ktx 1.20.0：提供 NotificationCompat.ProgressStyle 与 setRequestPromotedOngoing，
    // 下载通知才能升级为 Android 16+ 的实时活动（Live Update）。
    implementation("androidx.core:core-ktx:1.20.0")
    implementation("androidx.documentfile:documentfile:1.1.0")
    implementation("androidx.activity:activity-compose:1.13.1")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.11.1")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.11.1")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.11.1")
    implementation("androidx.compose.ui:ui")
    // material3 固定 1.5.0：1.4.x 稳定版没有 ContainedLoadingIndicator（带容器背景的形变加载指示器），
    // 它在 1.5.0-beta02 才加入。该版本属于 beta，但 API 已定稿，且项目原本就已在用 1.5.0-beta01。
    implementation("androidx.compose.material3:material3:1.5.0")
    implementation("androidx.compose.material:material-icons-extended")
    implementation("io.github.suqi8.coui.kmp:coui-ui-android:2.3.0")
    implementation("io.github.suqi8.coui.kmp:coui-preference-android:2.3.0")
    implementation("io.github.suqi8.coui.kmp:coui-blur-android:2.3.0")
    implementation("io.github.suqi8.coui.kmp:coui-icons-android:2.3.0")
    implementation("androidx.datastore:datastore-preferences:1.3.0")
    implementation("androidx.room:room-runtime:2.8.5")
    implementation("androidx.room:room-ktx:2.8.5")
    ksp("androidx.room:room-compiler:2.8.5")
    implementation("androidx.work:work-runtime-ktx:2.12.0")
    implementation("io.coil-kt:coil-compose:2.7.0")
    implementation(platform("org.jetbrains.kotlinx:kotlinx-coroutines-bom:1.11.0"))
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android")
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    // Use the APK Set matcher without pulling in bundletool's command line dependencies.
    implementation(files(stripBundletoolJar))
    // Bundletool passes Guava predicates to Java streams, which requires the JRE variant.
    implementation("com.google.guava:guava:33.8.0-jre") {
        attributes {
            attribute(
                TargetJvmEnvironment.TARGET_JVM_ENVIRONMENT_ATTRIBUTE,
                objects.named(TargetJvmEnvironment.STANDARD_JVM)
            )
        }
    }
    implementation("com.google.protobuf:protobuf-java:3.25.8")
    testImplementation("junit:junit:4.13.2")
    // GeckoView 内核：升级到 162（2026-12），此前为 160（2026-11）。
    // 浏览器内核直接渲染不可信网页，累积的沙箱逃逸、UAF、同源绕过等漏洞必须及时跟上。
    implementation("org.mozilla.geckoview:geckoview:$geckoViewVersion") {
        // Resolve a single Guava variant for both GeckoView and bundletool.
        exclude(group = "com.google.guava", module = "guava")
    }
    debugImplementation("androidx.compose.ui:ui-tooling")
}
