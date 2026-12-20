# GeckoView and Compose supply their consumer rules.
-keep class kotlin.coroutines.jvm.internal.** { *; }
-keep class kotlinx.coroutines.** { *; }

# 保留应用自身类（含 Serializable、Room/WorkManager 生成类与反射入口）
-keep class com.zex.zexbrowse.** { *; }
-keepclassmembers class * implements java.io.Serializable {
    static final long serialVersionUID;
    private static final java.io.ObjectStreamField[] serialPersistentFields;
    private void writeObject(java.io.ObjectOutputStream);
    private void readObject(java.io.ObjectInputStream);
    java.lang.Object writeReplace();
    java.lang.Object readResolve();
}
-keepattributes *Annotation*,Signature,InnerClasses,EnclosingMethod
-dontwarn org.mozilla.geckoview.**

# bundletool 使用 AutoValue 注解，运行时不需要这些注解类
-dontwarn com.google.auto.value.**
