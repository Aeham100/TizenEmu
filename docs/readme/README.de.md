[English](../../README.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Deutsch](README.de.md) · [Français](README.fr.md) · [Español](README.es.md) · [Português](README.pt.md) · [Italiano](README.it.md) · [Polski](README.pl.md) · [Türkçe](README.tr.md) · [العربية](README.ar.md) · [فارسی](README.fa.md) · [हिन्दी](README.hi.md) · [Indonesia](README.id.md) · [Tiếng Việt](README.vi.md) · [简体中文](README.zh-CN.md) · [日本語](README.ja.md) · [한국어](README.ko.md)

# TizenEmu

Experimentelles Android-App-Grundgerüst zum Ausführen von Tizen-Gastsystemen in echtem QEMU mit TCG-Softwareemulation.

## Status

Status: Dies ist noch kein fertiger Emulator. Das Repository enthält eine erste Kotlin-/Jetpack-Compose-Oberfläche, aber weder ein für Android gebautes QEMU noch einen vollständigen Image-Startablauf oder ein geprüftes APK. Der Start einer VM ist derzeit nicht implementiert.

## Build / निर्माण

Ziel: Android 8.0+, Compile-/Target-SDK 36, Paket com.tizenemu, Java 17 und arm64-v8a. Zum Build werden Android SDK, NDK, Gradle und Zugriff auf Google-Maven- sowie Maven-Central-Repositories benötigt. Dieser Stand enthält keinen Gradle-Wrapper und keine fertigen QEMU-Binärdateien.

## QEMU / Emulation

Vorgesehen sind echte qemu-system-aarch64- und qemu-system-arm-Binärdateien, TCG und SLIRP-Benutzernetzwerk. TCG ist Softwareemulation und kann langsam sein. Das Projekt ist als normale Android-App ohne root, Shizuku oder adb gedacht. Archivimport, Gaststart, Profile, Netzwerk, Snapshots, Aufnahme und Gerätebrücken sind noch nicht implementiert.

## Lizenz

Die App ist als freie Open-Source-Software vorgesehen. QEMU steht unter GPL-2.0; vor der Weitergabe müssen der entsprechende Quellcode und Hinweise enthalten sein. Derzeit wird kein APK bereitgestellt.
