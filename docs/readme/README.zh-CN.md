[English](../../README.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Deutsch](README.de.md) · [Français](README.fr.md) · [Español](README.es.md) · [Português](README.pt.md) · [Italiano](README.it.md) · [Polski](README.pl.md) · [Türkçe](README.tr.md) · [العربية](README.ar.md) · [فارسی](README.fa.md) · [हिन्दी](README.hi.md) · [Indonesia](README.id.md) · [Tiếng Việt](README.vi.md) · [简体中文](README.zh-CN.md) · [日本語](README.ja.md) · [한국어](README.ko.md)

# TizenEmu

用于在真实 QEMU 中通过 TCG 软件仿真运行 Tizen 客户系统的实验性 Android 应用框架。

## 状态：这还不是可用的模拟器。仓库包含初始 Kotlin 和 Jetpack Compose 界面，但尚未包含为 Android 构建的 QEMU、完整镜像启动流程或经过测试的 APK。目前尚未实现虚拟机启动。

状态：这还不是可用的模拟器。仓库包含初始 Kotlin 和 Jetpack Compose 界面，但尚未包含为 Android 构建的 QEMU、完整镜像启动流程或经过测试的 APK。目前尚未实现虚拟机启动。

## Build / निर्माण

目标：Android 8.0+、SDK 36、应用 ID com.tizenemu、Java 17 和 arm64-v8a。构建需要 Android SDK、NDK、Gradle，并可访问 Google Maven 和 Maven Central。本版本不含 Gradle wrapper 或可用的 QEMU 二进制文件。

## QEMU / Emulation

计划使用真实的 qemu-system-aarch64 和 qemu-system-arm、TCG 及 SLIRP 用户网络。TCG 是软件仿真，速度可能较慢。应用设计为无需 root、Shizuku 或 adb。镜像导入、客户机启动、配置档、网络、快照、录制和硬件桥接尚未实现。

## 许可证

本应用计划采用自由开源方式发布。QEMU 使用 GPL-2.0；分发时必须附带相应源代码和声明。目前不提供 APK。
