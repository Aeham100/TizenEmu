[English](../../README.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Deutsch](README.de.md) · [Français](README.fr.md) · [Español](README.es.md) · [Português](README.pt.md) · [Italiano](README.it.md) · [Polski](README.pl.md) · [Türkçe](README.tr.md) · [العربية](README.ar.md) · [فارسی](README.fa.md) · [हिन्दी](README.hi.md) · [Indonesia](README.id.md) · [Tiếng Việt](README.vi.md) · [简体中文](README.zh-CN.md) · [日本語](README.ja.md) · [한국어](README.ko.md)

# TizenEmu

Eksperymentalny szkielet aplikacji Android do uruchamiania systemów gościa Tizen w prawdziwym QEMU z programową emulacją TCG.

## Stan

Stan: to jeszcze nie jest działający emulator. Repozytorium zawiera wstępny interfejs Kotlin/Jetpack Compose, ale nie zawiera QEMU zbudowanego dla Androida, kompletnego procesu uruchamiania obrazów ani sprawdzonego APK. Uruchamianie maszyn wirtualnych nie jest jeszcze zaimplementowane.

## Build / निर्माण

Cel: Android 8.0+, compile/target SDK 36, pakiet com.tizenemu, Java 17 i arm64-v8a. Kompilacja wymaga Android SDK, NDK, Gradle oraz dostępu do Google Maven i Maven Central. Ta wersja nie zawiera Gradle wrappera ani gotowych plików binarnych QEMU.

## QEMU / Emulation

Plan obejmuje prawdziwe pliki qemu-system-aarch64 i qemu-system-arm, TCG oraz sieć użytkownika SLIRP. TCG to emulacja programowa i może działać wolno. Aplikacja ma działać bez root, Shizuku ani adb. Import archiwów, uruchamianie gościa, profile, sieć, migawki, nagrywanie i mosty sprzętowe nie są jeszcze zaimplementowane.

## Licencja

Aplikacja jest planowana jako wolne oprogramowanie open source. QEMU podlega GPL-2.0; odpowiedni kod źródłowy i informacje muszą towarzyszyć każdej dystrybucji. APK nie jest obecnie udostępniony.
