[English](../../README.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Deutsch](README.de.md) · [Français](README.fr.md) · [Español](README.es.md) · [Português](README.pt.md) · [Italiano](README.it.md) · [Polski](README.pl.md) · [Türkçe](README.tr.md) · [العربية](README.ar.md) · [فارسی](README.fa.md) · [हिन्दी](README.hi.md) · [Indonesia](README.id.md) · [Tiếng Việt](README.vi.md) · [简体中文](README.zh-CN.md) · [日本語](README.ja.md) · [한국어](README.ko.md)

# TizenEmu

Экспериментальный каркас Android-приложения для запуска гостевых систем Tizen в настоящем QEMU с программной эмуляцией TCG.

## Статус

Статус: это пока не готовый эмулятор. В репозитории есть начальный интерфейс на Kotlin и Jetpack Compose, но нет собранного QEMU для Android, полного процесса загрузки образов или проверенного APK. Запуск виртуальной машины пока не реализован.

## Build / निर्माण

Целевая конфигурация: Android 8.0+, compile/target SDK 36, приложение com.tizenemu, Java 17 и arm64-v8a. Сборка требует Android SDK, NDK, Gradle и доступа к репозиториям Google Maven и Maven Central. В этой версии нет Gradle wrapper и готовых бинарных файлов QEMU.

## QEMU / Emulation

Планируется использовать реальные qemu-system-aarch64 и qemu-system-arm, TCG и пользовательскую сеть SLIRP. TCG — программная эмуляция и может работать медленно. Проект задуман для обычного Android-приложения без root, Shizuku или adb. Импорт архива, загрузка гостя, профили, сеть, снимки, запись и аппаратные мосты ещё не реализованы.

## Лицензия

Приложение задумано как свободное ПО. QEMU распространяется по GPL-2.0; перед распространением сборки необходимо включить соответствующий исходный код и уведомления. APK пока не предоставляется.
