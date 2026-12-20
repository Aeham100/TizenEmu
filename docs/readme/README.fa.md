[English](../../README.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Deutsch](README.de.md) · [Français](README.fr.md) · [Español](README.es.md) · [Português](README.pt.md) · [Italiano](README.it.md) · [Polski](README.pl.md) · [Türkçe](README.tr.md) · [العربية](README.ar.md) · [فارسی](README.fa.md) · [हिन्दी](README.hi.md) · [Indonesia](README.id.md) · [Tiếng Việt](README.vi.md) · [简体中文](README.zh-CN.md) · [日本語](README.ja.md) · [한국어](README.ko.md)

<div dir="rtl">

# TizenEmu

چارچوب آزمایشی برنامه Android برای اجرای سیستم‌های مهمان Tizen در QEMU واقعی با شبیه‌سازی نرم‌افزاری TCG.

## وضعیت

وضعیت: این هنوز شبیه‌ساز آماده‌ای نیست. مخزن شامل رابط اولیه Kotlin و Jetpack Compose است، اما QEMU ساخته‌شده برای Android، روند کامل راه‌اندازی تصویر یا APK آزمایش‌شده ندارد. اجرای ماشین مجازی هنوز پیاده‌سازی نشده است.

## Build / निर्माण

هدف: Android 8.0+، SDK 36، بسته com.tizenemu، Java 17 و arm64-v8a. ساخت به Android SDK، NDK، Gradle و دسترسی به مخازن Google Maven و Maven Central نیاز دارد. این نسخه Gradle wrapper یا فایل‌های اجرایی آماده QEMU ندارد.

## QEMU / Emulation

استفاده از فایل‌های واقعی qemu-system-aarch64 و qemu-system-arm، ‏TCG و شبکه کاربری SLIRP برنامه‌ریزی شده است. TCG شبیه‌سازی نرم‌افزاری است و ممکن است کند باشد. برنامه برای کار بدون root، ‏Shizuku یا adb طراحی شده است. واردکردن تصویر، راه‌اندازی مهمان، نمایه‌ها، شبکه، snapshot، ضبط و پل‌های سخت‌افزاری هنوز پیاده‌سازی نشده‌اند.

## مجوز

این برنامه به‌عنوان نرم‌افزار آزاد و متن‌باز در نظر گرفته شده است. QEMU تحت GPL-2.0 است؛ کد منبع و اعلان‌های مربوط باید همراه هر توزیع ارائه شوند. فعلاً APK ارائه نمی‌شود.

</div>
