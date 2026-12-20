[English](../../README.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Deutsch](README.de.md) · [Français](README.fr.md) · [Español](README.es.md) · [Português](README.pt.md) · [Italiano](README.it.md) · [Polski](README.pl.md) · [Türkçe](README.tr.md) · [العربية](README.ar.md) · [فارسی](README.fa.md) · [हिन्दी](README.hi.md) · [Indonesia](README.id.md) · [Tiếng Việt](README.vi.md) · [简体中文](README.zh-CN.md) · [日本語](README.ja.md) · [한국어](README.ko.md)

# TizenEmu

Експериментальна основа Android-застосунку для запуску гостьових систем Tizen у справжньому QEMU із програмною емуляцією TCG.

## Стан

Стан: це ще не готовий емулятор. Репозиторій містить початковий інтерфейс Kotlin і Jetpack Compose, але не містить зібраного QEMU для Android, повного процесу завантаження образів або перевіреного APK. Запуск віртуальної машини поки не реалізований.

## Build / निर्माण

Цільова конфігурація: Android 8.0+, compile/target SDK 36, застосунок com.tizenemu, Java 17 та arm64-v8a. Для збирання потрібні Android SDK, NDK, Gradle і доступ до репозиторіїв Google Maven та Maven Central. У цій версії немає Gradle wrapper і готових бінарних файлів QEMU.

## QEMU / Emulation

Планується використовувати справжні qemu-system-aarch64 і qemu-system-arm, TCG та користувацьку мережу SLIRP. TCG — програмна емуляція, тому може працювати повільно. Проєкт задуманий для звичайного Android-застосунку без root, Shizuku чи adb. Імпорт архівів, завантаження гостя, профілі, мережа, знімки, запис і апаратні мости ще не реалізовані.

## Ліцензія

Застосунок задуманий як вільне ПЗ. QEMU поширюється за GPL-2.0; перед поширенням збірки потрібно включити відповідний вихідний код і повідомлення. APK поки не надається.
