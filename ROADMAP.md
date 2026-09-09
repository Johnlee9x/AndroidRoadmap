# Roadmap Android Native — Cơ bản đến Nâng cao

Đây là lộ trình đầy đủ đi kèm với project `AndroidRoadmap`. Mở app lên, bạn sẽ thấy
đúng 25 bài học này trên màn hình chính, có thể tick "hoàn thành" để theo dõi tiến độ.

Cách dùng project này:
1. Mở bằng Android Studio, chạy thử app (đã có sẵn 3 demo: Counter, Layouts, LazyColumn).
2. Với mỗi bài, bấm vào để xem **Nhiệm vụ** cụ thể cần tự viết code.
3. Một số bài cần thư viện chưa bật sẵn — mở `app/build.gradle.kts`, bỏ comment
   dòng dependency tương ứng (đã ghi chú rõ theo từng bài) rồi Sync lại project.
4. Code của bạn nên đặt trong package tương ứng, ví dụ `intermediate.room`,
   `advanced.di`, để giữ project gọn gàng theo từng chủ đề.

## Cơ bản

| # | Chủ đề | Trạng thái |
|---|--------|------------|
| 1 | Kotlin cơ bản (biến, hàm, class, null safety, collections) | Bài tập |
| 2 | Activity & Lifecycle | Bài tập |
| 3 | Layout cơ bản với Compose (Column/Row/Box/Modifier) | Có demo mẫu |
| 4 | State & Recomposition | Có demo mẫu |
| 5 | Xử lý sự kiện & Input (TextField, Button) | Bài tập |
| 6 | Navigation cơ bản | Có sẵn trong project, thêm route mới để luyện tập |
| 7 | Danh sách với LazyColumn | Có demo mẫu |

## Trung cấp

| # | Chủ đề | Trạng thái |
|---|--------|------------|
| 8 | ViewModel & UI State (StateFlow) | Bài tập |
| 9 | Coroutines & Flow | Bài tập |
| 10 | Room (lưu trữ dữ liệu cục bộ) | Bài tập |
| 11 | Gọi mạng với Retrofit | Bài tập |
| 12 | DataStore (thay SharedPreferences) | Bài tập |
| 13 | Tải ảnh với Coil | Bài tập |
| 14 | Material Design 3 & Theming | Bài tập (theme đã dựng sẵn, hãy tuỳ biến) |
| 15 | Runtime Permissions | Bài tập |
| 🎯 | **Mini-project: App Ghi chú** — ráp Bài 5, 6, 8-10, 12 thành 1 app hoàn chỉnh | Checkpoint |

## Nâng cao

| # | Chủ đề | Trạng thái |
|---|--------|------------|
| 16 | Dependency Injection với Hilt | Bài tập |
| 17 | Kiến trúc Clean/MVVM nhiều tầng | Bài tập |
| 18 | WorkManager (tác vụ nền) | Bài tập |
| 19 | Notification & Foreground Service | Bài tập |
| 20 | Unit Test & UI Test | Bài tập |
| 21 | Custom Layout & Canvas | Bài tập |
| 22 | Animation nâng cao | Bài tập |
| 23 | Performance & Memory Profiling | Bài tập |
| 24 | CI/CD & Publishing | Bài tập |
| 25 | Bảo mật ứng dụng (Keystore, R8, mã hoá) | Bài tập |
| 🎯 | **Mini-project: App Weather** — ráp Bài 11, 13, 16-18, 20, 25 thành 1 app hoàn chỉnh, có kiến trúc + test | Checkpoint |

## Gợi ý lộ trình học

- Đi tuần tự từ 1 → 25, đừng bỏ qua phần "Cơ bản" dù đã biết lập trình ngôn ngữ khác —
  Compose có mô hình tư duy khác hẳn XML View truyền thống.
- Sau mỗi bài Trung cấp/Nâng cao cần thư viện mới, hãy đọc kỹ trang tài liệu chính thức
  của thư viện đó (developer.android.com) trước khi code, thay vì chỉ copy.
- Khi hoàn thành một bài, quay lại `HomeScreen` và tick vào ô hoàn thành để theo dõi tiến độ.
- Đừng bỏ qua 2 mini-project 🎯 trong bảng trên (App Ghi chú, App Weather) — đây là chỗ kiểm tra
  bạn có thực sự ráp được các bài rời rạc thành 1 app hoàn chỉnh hay không, không chỉ hiểu từng
  phần riêng lẻ. Không tick hoàn thành nếu thiếu bất kỳ yêu cầu nào ghi trong phần "Nhiệm vụ".
