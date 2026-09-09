# AndroidRoadmap

Project thực hành Android Native, đi từ cơ bản đến nâng cao. Xem toàn bộ lộ trình
chi tiết tại [ROADMAP.md](ROADMAP.md).

## Bắt đầu

1. Mở thư mục `AndroidRoadmap` này bằng **Android Studio** (File → Open).
2. Đợi Gradle Sync xong lần đầu (đã build & test thành công bằng dòng lệnh khi tạo project).
3. Bấm Run ▶️ để chạy app trên máy ảo hoặc thiết bị thật (yêu cầu Android 8.0 / API 26 trở lên).
4. Trên màn hình chính, chọn một bài học để xem mô tả + nhiệm vụ, hoặc mở demo mẫu có sẵn.

## Thông số kỹ thuật

- Kotlin 2.4.20, Jetpack Compose (Compose BOM 2026.08.00), Material 3
- AGP 9.4.0 (dùng Kotlin support tích hợp sẵn của AGP, không cần plugin `kotlin-android` riêng)
- Gradle 9.7.1 · compileSdk/targetSdk 37 · minSdk 26

## Cấu trúc thư mục chính

```
app/src/main/java/com/duylee/androidroadmap/
├── data/           # Danh sách chủ đề roadmap (RoadmapData.kt)
├── navigation/      # NavHost điều hướng giữa các màn hình
├── ui/screens/       # HomeScreen, TopicDetailScreen
├── ui/screens/basics/ # Các demo mẫu: Counter, Layouts, LazyList
└── ui/theme/         # Màu sắc, typography, Material3 theme
```

Khi học tới các bài Trung cấp/Nâng cao cần thư viện mới (Room, Retrofit, Hilt, ...),
mở `app/build.gradle.kts` và bỏ comment dependency tương ứng — đã ghi chú rõ áp dụng
cho bài nào.

## Build bằng dòng lệnh (tuỳ chọn)

Nếu muốn build ngoài Android Studio:

```bash
./gradlew assembleDebug
```

Project được tạo trên máy này với Gradle cài qua Homebrew (`brew install gradle`) chỉ để
sinh wrapper và build thử — có thể gỡ bằng `brew uninstall gradle` nếu không cần dùng
Gradle ngoài Android Studio.
