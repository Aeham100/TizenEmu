[English](../../README.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Deutsch](README.de.md) · [Français](README.fr.md) · [Español](README.es.md) · [Português](README.pt.md) · [Italiano](README.it.md) · [Polski](README.pl.md) · [Türkçe](README.tr.md) · [العربية](README.ar.md) · [فارسی](README.fa.md) · [हिन्दी](README.hi.md) · [Indonesia](README.id.md) · [Tiếng Việt](README.vi.md) · [简体中文](README.zh-CN.md) · [日本語](README.ja.md) · [한국어](README.ko.md)

<div dir="rtl">

# TizenEmu

هيكل تجريبي لتطبيق Android يهدف إلى تشغيل أنظمة Tizen ضيفة داخل QEMU حقيقي باستخدام محاكاة TCG البرمجية.

## الحالة

الحالة: هذا ليس محاكيًا جاهزًا للعمل بعد. يحتوي المستودع على واجهة أولية باستخدام Kotlin وJetpack Compose، لكنه لا يتضمن QEMU مبنيًا لـ Android أو مسار إقلاع كاملًا للصور أو APK تم اختباره. تشغيل الآلات الافتراضية غير مطبق حاليًا.

## Build / निर्माण

الهدف: Android 8.0+ وSDK 36 والتطبيق com.tizenemu وJava 17 وarm64-v8a. يتطلب البناء Android SDK وNDK وGradle وإمكانية الوصول إلى مستودعات Google Maven وMaven Central. لا يتضمن هذا الإصدار Gradle wrapper أو ملفات QEMU الثنائية الجاهزة.

## QEMU / Emulation

من المخطط استخدام الملفين الحقيقيين qemu-system-aarch64 وqemu-system-arm وTCG وشبكة المستخدم SLIRP. TCG محاكاة برمجية وقد تكون بطيئة. صُمم التطبيق ليعمل دون root أو Shizuku أو adb. استيراد الصور وتشغيل الضيف والملفات التعريفية والشبكة واللقطات والتسجيل وجسور الأجهزة لم تُنفذ بعد.

## الترخيص

يُخطط أن يكون التطبيق برنامجًا حرًا مفتوح المصدر. يخضع QEMU لترخيص GPL-2.0؛ ويجب إرفاق المصدر والإشعارات المناسبة مع أي توزيع. لا يتوفر APK حاليًا.

</div>
