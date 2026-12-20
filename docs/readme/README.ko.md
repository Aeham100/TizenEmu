[English](../../README.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Deutsch](README.de.md) · [Français](README.fr.md) · [Español](README.es.md) · [Português](README.pt.md) · [Italiano](README.it.md) · [Polski](README.pl.md) · [Türkçe](README.tr.md) · [العربية](README.ar.md) · [فارسی](README.fa.md) · [हिन्दी](README.hi.md) · [Indonesia](README.id.md) · [Tiếng Việt](README.vi.md) · [简体中文](README.zh-CN.md) · [日本語](README.ja.md) · [한국어](README.ko.md)

# TizenEmu

실제 QEMU에서 TCG 소프트웨어 에뮬레이션으로 Tizen 게스트 시스템을 실행하기 위한 실험적 Android 앱 뼈대입니다.

## 상태

상태: 아직 작동하는 에뮬레이터가 아닙니다. 저장소에는 Kotlin 및 Jetpack Compose 초기 UI가 있지만 Android용 QEMU, 완전한 이미지 부팅 과정, 검증된 APK는 없습니다. VM 시작 기능은 아직 구현되지 않았습니다.

## Build / निर्माण

대상: Android 8.0 이상, SDK 36, 앱 ID com.tizenemu, Java 17, arm64-v8a. 빌드에는 Android SDK, NDK, Gradle 및 Google Maven과 Maven Central 접근이 필요합니다. 이 버전에는 Gradle wrapper와 준비된 QEMU 바이너리가 없습니다.

## QEMU / Emulation

실제 qemu-system-aarch64 및 qemu-system-arm, TCG, SLIRP 사용자 네트워크를 사용할 계획입니다. TCG는 소프트웨어 에뮬레이션이므로 느릴 수 있습니다. root, Shizuku, adb 없이 작동하도록 설계됩니다. 이미지 가져오기, 게스트 부팅, 프로필, 네트워크, 스냅샷, 녹화, 하드웨어 브리지는 아직 구현되지 않았습니다.

## 라이선스

앱은 자유 오픈소스 소프트웨어로 제공할 계획입니다. QEMU는 GPL-2.0을 따르며 배포 시 해당 소스와 고지를 포함해야 합니다. 현재 APK는 제공되지 않습니다.
