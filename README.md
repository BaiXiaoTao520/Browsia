# Browsia

[English](README.md) | [简体中文](README.zh-CN.md)

> [!CAUTION]
> **All software in this project is open source and free, with no paid unlock features.**
>
> Browsia and other open-source software released in this project are provided free of charge. There are no in-app purchases, memberships, activation codes, or any other form of "paid unlock" feature.
>
> Open-source code means anyone can compile, modify, and redistribute it. If the version you are using asks for a paid unlock (for example, requiring a card key, activation code, or payment to enable features), **it is an unauthorized pirated/modified build and is not released by this project**. Please stop using it and uninstall it immediately, and obtain the app from the Releases page of this repository instead.

Browsia is an open-source Android browser built with **GeckoView (Firefox engine)**, Kotlin, and Jetpack Compose, offering two independent interface styles: **Material 3** and **COUI (ColorOS 17 style)**.

- Supports Android 14 (API 34) and above, with support for Android 17 (API 37)
- License: [Mozilla Public License 2.0](LICENSE)

## Features

**Browsing**

- GeckoView web rendering, combined address/search bar, forward/back/refresh, and multi-tab support
- Private tabs: closed and their cookies/cache cleared when you exit
- Quick-access bookmarks, locally stored browsing history, and bookmark data
- Custom browser user agent (UA), with a built-in one-tap desktop mode toggle

**Interface**

- Two independent interface styles: Material 3 and COUI (ColorOS 17 style), switchable in the app
- Dynamic color, with System / Light / Dark modes
- Built-in Dark Reader for forcing dark mode on web pages
- 8 built-in color themes + a custom color picker (hue/saturation panel + lightness slider + HEX input)
- Simplified Chinese, Traditional Chinese, and English interface languages, switchable inside the app

**Security & Privacy**

- URL safety scanning: phishing, impersonation, punycode, suspicious TLDs, direct IP connections, certificate anomalies, and mixed content, all determined locally
- HTTPS-Only: prefer encrypted connections, applied to all tabs or private tabs only
- Ad blocking: built-in uBlock Origin extension together with GeckoView tracking protection blocks ad and tracker requests, with a dedicated uBlock Origin dashboard for filter rules and a cumulative blocked count
- Web permissions for clipboard, external app launching, and microphone can each be set to Ask / Allow / Deny

**App Recommendations**

- Curated tools and creative apps; direct APK links download inside the app, while web/cloud-drive links provide instructions to open them

**Downloads**

- Web download capture, resumable downloads with pause/resume (continues from the breakpoint after pausing)
- Download progress notifications, automatically upgraded to Live Updates on Android 16+ for lock screen and status bar visibility
- APK SHA-256 verification, calculated automatically after download for comparison with official hashes
- Download directory can be internal storage or any user-authorized external directory

## Building

The project is built with Gradle. Release artifacts are produced automatically by the GitHub Actions workflows configured in this repository, with verification files included.

```bash
# Debug build
./gradlew assembleDebug

# Release build
./gradlew assembleRelease
```

<!-- coderabbit-ai-generated:v1 -->

<!-- coderabbit-ai-generated-section:v1:b2c9f0c9feb104602bb4afeeb0a86923902e39224fa5fe5f549578d99a7cb75a -->

Signing and optional service configuration required for release builds are provided by the maintainer in the build environment and are not distributed with the repository.

### Afdian Sponsor List

The "Browsia Sponsors" panel on the About page calls the Afdian open API directly to query sponsor records. Credentials are not distributed with the repository:

- CI: configure `AFDIAN_USER_ID` and `AFDIAN_TOKEN` in the repository Secrets
- Local: add `afdian.userId` and `afdian.token` to `~/.gradle/gradle.properties`

When either value is missing, the panel shows "Afdian credentials not configured" and makes no request. Credentials are embedded in the APK at build time and can be extracted by decompilation; configure them only when the sponsor list needs to be displayed, and rotate them regularly in the developer console.

<!-- /coderabbit-ai-generated:v1 -->

## Open-Source Projects Used

This project is built on the following open-source projects. Thanks to their authors and contributors:

| Project | Purpose | License |
| --- | --- | --- |
| [GeckoView](https://gitlab.com/oseifert/geckoview) / [Mozilla Firefox](https://github.com/mozilla/gecko-dev) | Web rendering engine | MPL 2.0 |
| [Jetpack Compose](https://github.com/androidx/androidx) | Declarative UI framework | Apache 2.0 |
| [Material Design 3](https://github.com/material-components/material-components-android) | UI design guidelines and components | Apache 2.0 |
| [COUI](https://github.com/suqi8/coui) | COUI (ColorOS 17 style) UI component library | Apache 2.0 |
| [uBlock Origin](https://github.com/gorhill/uBlock) | Built-in ad blocking extension | GPL-3.0 |
| [Dark Reader](https://github.com/darkreader/darkreader) | Built-in force dark mode extension | MIT |
| [OkHttp](https://github.com/square/okhttp) | Network requests | Apache 2.0 |
| [Coil](https://github.com/coil-kt/coil) | Image loading | Apache 2.0 |
| [Room](https://github.com/androidx/androidx) | Local database | Apache 2.0 |
| [DataStore](https://github.com/androidx/androidx) | Preference storage | Apache 2.0 |
| [WorkManager](https://github.com/androidx/androidx) | Background download tasks | Apache 2.0 |
| [Kotlin Coroutines](https://github.com/Kotlin/kotlinx.coroutines) | Async and concurrency | Apache 2.0 |

## Additional Terms

In addition to the [Mozilla Public License 2.0](LICENSE), when distributing modified versions of this program, you **must not**:

1. **Remove or alter copyright notices, license text, or author attribution**, including information in this README, the in-app "About" page, and this repository's history.
2. **Conceal modifications**: do not present a modified version as an unmodified original, and do not use the same or similar name, icon, or package name in a way that confuses users.
3. **Add any form of paid unlock mechanism**, including but not limited to in-app purchases, memberships, card keys, or activation codes. This program and its derivatives must remain completely free.
4. **Remove or bypass security and privacy features**, including URL safety scanning, HTTPS-Only, ad blocking, and private browsing data clearing.
5. **Embed ads, tracking code, or data collection without user consent**, including but not limited to telemetry, analytics SDKs, and abuse of clipboard/contacts permissions.
6. **Publish in the name of this project**, implying that you are the author or an official release of this project.

Modified versions must retain the above restrictions, and any redistributor is obligated to pass these terms on to downstream recipients.

## Sponsorship & Support

If my work has helped you even a little, buying me a cup of milk tea is the greatest encouragement ☕

**[Click here to sponsor](https://ifdian.net/a/ZexWanWu)**

Supporting this project through Afdian helps with future feature development, maintenance, and testing device costs. Sponsorship is completely voluntary and does not affect access to any features.
