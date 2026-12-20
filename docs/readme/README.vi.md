[English](../../README.md) · [Русский](README.ru.md) · [Українська](README.uk.md) · [Deutsch](README.de.md) · [Français](README.fr.md) · [Español](README.es.md) · [Português](README.pt.md) · [Italiano](README.it.md) · [Polski](README.pl.md) · [Türkçe](README.tr.md) · [العربية](README.ar.md) · [فارسی](README.fa.md) · [हिन्दी](README.hi.md) · [Indonesia](README.id.md) · [Tiếng Việt](README.vi.md) · [简体中文](README.zh-CN.md) · [日本語](README.ja.md) · [한국어](README.ko.md)

# TizenEmu

Khung ứng dụng Android thử nghiệm nhằm chạy hệ điều hành khách Tizen trong QEMU thật bằng mô phỏng phần mềm TCG.

## Trạng thái

Trạng thái: đây chưa phải trình mô phỏng hoạt động hoàn chỉnh. Kho mã có giao diện Kotlin và Jetpack Compose ban đầu, nhưng chưa có QEMU được biên dịch cho Android, quy trình khởi động ảnh đầy đủ hoặc APK đã kiểm thử. Khởi chạy máy ảo chưa được triển khai.

## Build / निर्माण

Mục tiêu: Android 8.0+, SDK 36, ứng dụng com.tizenemu, Java 17 và arm64-v8a. Việc biên dịch cần Android SDK, NDK, Gradle và quyền truy cập Google Maven cùng Maven Central. Phiên bản này chưa có Gradle wrapper hoặc tệp nhị phân QEMU sẵn dùng.

## QEMU / Emulation

Dự kiến sử dụng các tệp thực qemu-system-aarch64 và qemu-system-arm, TCG và mạng người dùng SLIRP. TCG là mô phỏng phần mềm nên có thể chậm. Ứng dụng được thiết kế để hoạt động không cần root, Shizuku hoặc adb. Nhập ảnh, khởi động máy khách, cấu hình hồ sơ, mạng, snapshot, ghi hình và cầu nối phần cứng chưa được triển khai.

## Giấy phép

Ứng dụng dự kiến là phần mềm tự do, mã nguồn mở. QEMU theo GPL-2.0; mã nguồn và thông báo liên quan phải đi kèm mọi bản phân phối. Hiện chưa có APK.
