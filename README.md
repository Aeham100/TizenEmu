[English](README.md) · [Русский](docs/readme/README.ru.md) · [Українська](docs/readme/README.uk.md) · [Deutsch](docs/readme/README.de.md) · [Français](docs/readme/README.fr.md) · [Español](docs/readme/README.es.md) · [Português](docs/readme/README.pt.md) · [Italiano](docs/readme/README.it.md) · [Polski](docs/readme/README.pl.md) · [Türkçe](docs/readme/README.tr.md) · [العربية](docs/readme/README.ar.md) · [فارسی](docs/readme/README.fa.md) · [हिन्दी](docs/readme/README.hi.md) · [Indonesia](docs/readme/README.id.md) · [Tiếng Việt](docs/readme/README.vi.md) · [简体中文](docs/readme/README.zh-CN.md) · [日本語](docs/readme/README.ja.md) · [한국어](docs/readme/README.ko.md)

# TizenEmu

TizenEmu is an Android application project intended to host real Tizen guest systems in QEMU using TCG software emulation. It targets `com.tizenemu`, Android 8.0+, and currently includes an early Compose UI scaffold.

> **Status: experimental scaffold, not a working emulator release.** The Android UI source is present, but this repository does not yet contain a built Android QEMU executable, a complete VM/image pipeline, or a tested APK. Starting a VM is not available in this source snapshot. No release APK is being represented as ready.

## Current implementation

- Kotlin and Jetpack Compose project structure with Material 3, app metadata, and the initial library screen.
- Android document picker and background extraction of gzip-compressed tar archives into app-private VM storage. The importer rejects unsafe archive paths, preserves only links that resolve within the extracted image directory, skips special files, and applies an expansion limit.
- VM configuration data types for Mobile, TV, and Watch profiles, with validated resource and port-forward settings.
- A QEMU argument builder that constructs a TCG/SLIRP command line. It is not connected to a boot service and has no packaged QEMU executable behind it yet.
- TCG software emulation messaging in the UI.
- QEMU launch is intentionally guarded: the app reports that the native executable and guest display integration must be packaged, rather than pretending a guest has started.

## Planned runtime requirements

The intended native build must provide real `qemu-system-aarch64` and `qemu-system-arm` binaries compiled for Android with TCG and user-mode SLIRP networking. The final app must package those binaries under `lib/arm64-v8a/` and execute them from the app's native-library directory. VM disk images and configuration belong in private app storage; user file exchange should use Android's Storage Access Framework. TCG is software emulation and can be slow, especially for large guests.

A valid guest archive must contain a bootable kernel, root filesystem, and any required firmware/configuration. Merely importing a `.tar.gz` does not make an arbitrary archive bootable. Tizen Mobile, TV, and wearable images need separate device configuration and input mapping. The native image parser, boot configuration, display/input bridge, guest networking integration, and these profile implementations are not complete yet.

## Build

The project is configured for compile/target SDK 36, min SDK 26, Java 17, and arm64-v8a. It uses Android Gradle Plugin, Kotlin, and Compose dependencies from Google's and Maven Central repositories. A compatible Android SDK, NDK, JDK, and Gradle installation plus network access to those package repositories are needed. This checkout does not include a Gradle wrapper or native QEMU build output yet. Build instructions will be added once the native build and reproducible APK pipeline are implemented and tested.

## Privacy and Android integration

The intended design runs as a normal app under its own Android UID and works without root, Shizuku, or adb. This scaffold does not request privileged access. It currently does not implement the foreground VM service, device passthrough, snapshots, recording, Bluetooth bridge, guest terminal, or port forwarding. Do not rely on this version to run a VM or provide those features.

## License

The application is intended to be free/open-source software. QEMU is distributed under GPL-2.0; all QEMU source modifications and corresponding notices must accompany a distributable build. See `LICENSE` and the upstream QEMU license and component notices before redistributing binaries. No APK is currently supplied.
