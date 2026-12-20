[English](../../README.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Deutsch](README.de.md) · [Français](README.fr.md) · [Español](README.es.md) · [Português](README.pt.md) · [Italiano](README.it.md) · [Polski](README.pl.md) · [Türkçe](README.tr.md) · [العربية](README.ar.md) · [فارسی](README.fa.md) · [हिन्दी](README.hi.md) · [Indonesia](README.id.md) · [Tiếng Việt](README.vi.md) · [简体中文](README.zh-CN.md) · [日本語](README.ja.md) · [한국어](README.ko.md)

# TizenEmu

実際の QEMU で TCG ソフトウェアエミュレーションを使い、Tizen ゲストシステムを実行するための実験的な Android アプリのひな型です。

## 状態：まだ動作するエミュレーターではありません。リポジトリには Kotlin と Jetpack Compose による初期 UI がありますが、Android 向け QEMU、完全なイメージ起動手順、検証済み APK は含まれていません。VM 起動は未実装です。

状態：まだ動作するエミュレーターではありません。リポジトリには Kotlin と Jetpack Compose による初期 UI がありますが、Android 向け QEMU、完全なイメージ起動手順、検証済み APK は含まれていません。VM 起動は未実装です。

## Build / निर्माण

対象：Android 8.0 以降、SDK 36、アプリ ID com.tizenemu、Java 17、arm64-v8a。ビルドには Android SDK、NDK、Gradle と Google Maven および Maven Central への接続が必要です。この版には Gradle wrapper と QEMU バイナリはありません。

## QEMU / Emulation

実際の qemu-system-aarch64 と qemu-system-arm、TCG、SLIRP ユーザーネットワークを利用する予定です。TCG はソフトウェアエミュレーションのため、低速になる場合があります。root、Shizuku、adb なしで動作する設計です。イメージ取込、ゲスト起動、プロファイル、ネットワーク、スナップショット、録画、ハードウェア連携は未実装です。

## ライセンス

本アプリは自由なオープンソースソフトウェアとして計画されています。QEMU は GPL-2.0 であり、配布物には該当するソースコードと告知を含める必要があります。APK はまだありません。
