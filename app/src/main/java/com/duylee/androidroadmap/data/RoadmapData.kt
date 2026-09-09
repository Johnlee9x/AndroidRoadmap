package com.duylee.androidroadmap.data

import com.duylee.androidroadmap.data.Level.CO_BAN
import com.duylee.androidroadmap.data.Level.NANG_CAO
import com.duylee.androidroadmap.data.Level.TRUNG_CAP

/**
 * Toàn bộ lộ trình Android Native, từ cơ bản đến nâng cao.
 * Chi tiết đầy đủ hơn xem tại ROADMAP.md ở thư mục gốc project.
 */
val roadmapTopics: List<RoadmapTopic> = listOf(
    RoadmapTopic(
        id = 1,
        level = CO_BAN,
        title = "Kotlin cơ bản",
        summary = "Biến, hàm, class/object, null safety, collections.",
        task = "Viết vài hàm Kotlin thuần (không liên quan UI) trong package `basics.kotlin`: " +
            "tính giai thừa, kiểm tra số nguyên tố, lọc danh sách bằng filter/map. " +
            "Không cần Activity, chạy thử bằng Unit Test.",
        hints = listOf("val vs var", "data class", "?. và ?:", "List/Map/filter/map/reduce")
    ),
    RoadmapTopic(
        id = 2,
        level = CO_BAN,
        title = "Activity & Lifecycle",
        summary = "Vòng đời Activity: onCreate, onStart, onResume, onPause, onStop, onDestroy.",
        task = "Thêm log (Log.d) vào từng hàm lifecycle của MainActivity, chạy app, bấm Home/Back " +
            "và quan sát Logcat để hiểu thứ tự gọi.",
        hints = listOf("ComponentActivity", "Logcat", "onSaveInstanceState")
    ),
    RoadmapTopic(
        id = 3,
        level = CO_BAN,
        title = "Layout cơ bản với Compose",
        summary = "Column, Row, Box và Modifier (padding, size, background, alignment).",
        task = "Xem màn hình demo, sau đó tự tạo một layout profile card (avatar tròn, tên, mô tả) " +
            "chỉ dùng Column/Row/Box.",
        hints = listOf("Modifier.padding", "Arrangement", "Alignment", "clip(CircleShape)"),
        demoRoute = "demo/layouts"
    ),
    RoadmapTopic(
        id = 4,
        level = CO_BAN,
        title = "State & Recomposition",
        summary = "remember, mutableStateOf, vì sao Compose tự vẽ lại UI khi state đổi.",
        task = "Xem demo bộ đếm (Counter), sau đó tự làm thêm nút Reset và giới hạn không cho số âm.",
        hints = listOf("remember { mutableStateOf(0) }", "recomposition", "state hoisting"),
        demoRoute = "demo/counter"
    ),
    RoadmapTopic(
        id = 5,
        level = CO_BAN,
        title = "Xử lý sự kiện & Input",
        summary = "Button, TextField, onClick, onValueChange.",
        task = "Tạo màn hình form đăng nhập giả lập: 2 TextField (email, mật khẩu) + Button, " +
            "hiển thị Toast hoặc Text thông báo khi bấm.",
        hints = listOf("OutlinedTextField", "Toast.makeText", "keyboardOptions")
    ),
    RoadmapTopic(
        id = 6,
        level = CO_BAN,
        title = "Navigation cơ bản",
        summary = "Điều hướng nhiều màn hình, truyền tham số qua route.",
        task = "Chính project này đã dùng Navigation-Compose (xem RoadmapNavHost.kt). " +
            "Hãy thử thêm 1 route mới nhận tham số (ví dụ truyền topicId) và đọc lại bằng backStackEntry.",
        hints = listOf("NavHost", "composable(route)", "navController.navigate", "argument")
    ),
    RoadmapTopic(
        id = 7,
        level = CO_BAN,
        title = "Danh sách với LazyColumn",
        summary = "Hiển thị danh sách hiệu quả (tương đương RecyclerView ở XML View).",
        task = "Xem demo danh sách, sau đó thêm chức năng bấm vào 1 item để xoá nó khỏi danh sách.",
        hints = listOf("LazyColumn", "items(list, key = ...)", "mutableStateListOf"),
        demoRoute = "demo/lazylist"
    ),
    RoadmapTopic(
        id = 8,
        level = TRUNG_CAP,
        title = "ViewModel & UI State",
        summary = "Tách logic khỏi UI, giữ state qua xoay màn hình, StateFlow.",
        task = "Tạo package `intermediate.viewmodel`. Viết CounterViewModel dùng StateFlow, " +
            "collect bằng collectAsStateWithLifecycle() trong 1 màn hình mới.",
        hints = listOf("class X : ViewModel()", "MutableStateFlow", "viewModel()", "collectAsStateWithLifecycle")
    ),
    RoadmapTopic(
        id = 9,
        level = TRUNG_CAP,
        title = "Coroutines & Flow",
        summary = "launch, suspend fun, Dispatchers, Flow cơ bản.",
        task = "Bỏ comment dependency kotlinx-coroutines trong app/build.gradle.kts. " +
            "Viết 1 suspend fun giả lập delay 2 giây rồi trả về dữ liệu, gọi trong viewModelScope.launch.",
        hints = listOf("viewModelScope.launch", "delay()", "withContext(Dispatchers.IO)", "flow { emit(...) }")
    ),
    RoadmapTopic(
        id = 10,
        level = TRUNG_CAP,
        title = "Room (lưu trữ cục bộ)",
        summary = "Database SQLite qua Room: Entity, DAO, Database.",
        task = "Bỏ comment dependency Room + plugin KSP. Tạo package `intermediate.room` với " +
            "NoteEntity, NoteDao (insert/getAll/delete), AppDatabase. Hiển thị danh sách ghi chú " +
            "bằng LazyColumn + ViewModel.",
        hints = listOf("@Entity", "@Dao", "@Database", "Room.databaseBuilder", "Flow<List<T>> trong DAO")
    ),
    RoadmapTopic(
        id = 11,
        level = TRUNG_CAP,
        title = "Gọi mạng với Retrofit",
        summary = "Gọi REST API, parse JSON, hiển thị dữ liệu thật.",
        task = "Bỏ comment dependency Retrofit. Gọi thử 1 API công khai (vd https://dog.ceo/api/breeds/image/random), " +
            "hiển thị kết quả bằng Text hoặc AsyncImage.",
        hints = listOf("interface ApiService", "Retrofit.Builder()", "suspend fun trong interface", "sealed class UiState")
    ),
    RoadmapTopic(
        id = 12,
        level = TRUNG_CAP,
        title = "DataStore",
        summary = "Lưu preferences hiện đại, thay thế SharedPreferences.",
        task = "Bỏ comment dependency DataStore. Lưu trạng thái dark mode người dùng chọn, " +
            "đọc lại khi mở app lần sau.",
        hints = listOf("preferencesDataStore", "edit { prefs -> ... }", "Flow<Preferences>")
    ),
    RoadmapTopic(
        id = 13,
        level = TRUNG_CAP,
        title = "Tải ảnh với Coil",
        summary = "Hiển thị ảnh từ URL, cache, placeholder/error.",
        task = "Bỏ comment dependency Coil. Dùng AsyncImage để hiển thị ảnh từ API ở Bài 11.",
        hints = listOf("AsyncImage(model = url, ...)", "ContentScale.Crop", "placeholder")
    ),
    RoadmapTopic(
        id = 14,
        level = TRUNG_CAP,
        title = "Material Design 3 & Theming",
        summary = "Color scheme, dynamic color, dark/light theme nhất quán.",
        task = "Project đã có AndroidRoadmapTheme (ui/theme). Hãy tuỳ biến lại bảng màu " +
            "và thử bật/tắt dynamicColor để thấy sự khác biệt trên Android 12+.",
        hints = listOf("MaterialTheme.colorScheme", "dynamicColorScheme", "Typography")
    ),
    RoadmapTopic(
        id = 15,
        level = TRUNG_CAP,
        title = "Runtime Permissions",
        summary = "Xin quyền lúc chạy (camera, vị trí, thông báo...).",
        task = "Thêm quyền CAMERA vào Manifest, dùng rememberLauncherForActivityResult để xin quyền " +
            "và hiển thị trạng thái được cấp/từ chối.",
        hints = listOf("ActivityResultContracts.RequestPermission", "ContextCompat.checkSelfPermission")
    ),
    RoadmapTopic(
        id = 100,
        level = TRUNG_CAP,
        title = "Mini-project: App Ghi chú",
        summary = "Ráp toàn bộ Cơ bản + Trung cấp thành 1 app hoàn chỉnh, không phải demo rời rạc.",
        task = "Tạo package `project.notes`. Yêu cầu: danh sách ghi chú lưu bằng Room " +
            "(Bài 10), thêm/sửa/xoá ghi chú qua TextField + Button (Bài 5), điều hướng " +
            "giữa màn hình danh sách và màn hình chi tiết bằng Navigation (Bài 6), state " +
            "quản lý qua ViewModel + StateFlow (Bài 8-9), và 1 nút bật/tắt dark mode lưu " +
            "bằng DataStore (Bài 12) để giữ lựa chọn qua các lần mở app. " +
            "Không tick hoàn thành nếu thiếu 1 trong 5 phần trên.",
        hints = listOf(
            "Room + DAO trả về Flow<List<Note>>",
            "ViewModel expose StateFlow<List<Note>>",
            "NavHost 2 route: list -> detail/{noteId}",
            "DataStore lưu Boolean isDarkMode",
            "Đừng để UI gọi thẳng Room/DataStore, luôn qua ViewModel"
        ),
        isMiniProject = true
    ),
    RoadmapTopic(
        id = 16,
        level = NANG_CAO,
        title = "Dependency Injection với Hilt",
        summary = "Quản lý vòng đời & inject dependency tự động.",
        task = "Bỏ comment dependency + plugin Hilt. Đánh dấu Application bằng @HiltAndroidApp, " +
            "inject 1 Repository giả vào ViewModel bằng @Inject.",
        hints = listOf("@HiltAndroidApp", "@AndroidEntryPoint", "@HiltViewModel", "@Inject constructor")
    ),
    RoadmapTopic(
        id = 17,
        level = NANG_CAO,
        title = "Kiến trúc Clean/MVVM nhiều tầng",
        summary = "Tách rõ data/domain/presentation, chuẩn bị cho multi-module.",
        task = "Tổ chức lại 1 tính năng đã làm (vd Notes) theo 3 tầng: data (Room/API), " +
            "domain (UseCase, Repository interface), presentation (ViewModel + UI).",
        hints = listOf("Repository pattern", "UseCase", "single source of truth")
    ),
    RoadmapTopic(
        id = 18,
        level = NANG_CAO,
        title = "WorkManager",
        summary = "Chạy tác vụ nền đáng tin cậy, kể cả khi app bị kill.",
        task = "Bỏ comment dependency WorkManager. Tạo 1 Worker in log định kỳ, enqueue bằng " +
            "PeriodicWorkRequest và quan sát qua Logcat/adb.",
        hints = listOf("class MyWorker : CoroutineWorker", "WorkManager.getInstance(context)")
    ),
    RoadmapTopic(
        id = 19,
        level = NANG_CAO,
        title = "Notification & Foreground Service",
        summary = "Hiển thị thông báo hệ thống, chạy service trên nền có thông báo.",
        task = "Tạo NotificationChannel, hiển thị 1 notification khi bấm nút trong app. " +
            "Nâng cao hơn: thử 1 Foreground Service đơn giản (vd đếm thời gian).",
        hints = listOf("NotificationChannel", "NotificationCompat.Builder", "startForeground")
    ),
    RoadmapTopic(
        id = 20,
        level = NANG_CAO,
        title = "Unit Test & UI Test",
        summary = "JUnit cho logic, Compose UI Test cho giao diện.",
        task = "Viết Unit Test cho ViewModel ở Bài 8 (kiểm tra state đổi đúng). " +
            "Viết 1 Compose UI Test kiểm tra bấm nút Counter tăng đúng số.",
        hints = listOf("@Test", "assertEquals", "createComposeRule()", "onNodeWithText(...).performClick()")
    ),
    RoadmapTopic(
        id = 21,
        level = NANG_CAO,
        title = "Custom Layout & Canvas",
        summary = "Vẽ tuỳ chỉnh với Canvas, đo đạc layout riêng.",
        task = "Vẽ 1 biểu đồ tròn (pie chart) đơn giản bằng Canvas trong Compose từ 1 danh sách số liệu.",
        hints = listOf("Canvas { drawArc(...) }", "Modifier.drawBehind", "Layout composable")
    ),
    RoadmapTopic(
        id = 22,
        level = NANG_CAO,
        title = "Animation nâng cao",
        summary = "animate*AsState, AnimatedVisibility, transition tuỳ biến.",
        task = "Thêm animation mượt cho danh sách ở Bài 7 khi thêm/xoá item, và animate màu nền " +
            "khi Counter đạt 1 mốc nào đó.",
        hints = listOf("animateDpAsState", "AnimatedVisibility", "updateTransition")
    ),
    RoadmapTopic(
        id = 23,
        level = NANG_CAO,
        title = "Performance & Memory",
        summary = "Dùng Android Studio Profiler tìm rò rỉ bộ nhớ, recomposition thừa.",
        task = "Mở Layout Inspector + Compose Recomposition Counts, tìm 1 chỗ bị recompose thừa " +
            "trong project rồi tối ưu bằng remember/derivedStateOf.",
        hints = listOf("Layout Inspector", "derivedStateOf", "@Stable/@Immutable")
    ),
    RoadmapTopic(
        id = 24,
        level = NANG_CAO,
        title = "CI/CD & Publishing",
        summary = "Tự động build/test bằng GitHub Actions, build APK/AAB để phát hành.",
        task = "Viết 1 file .github/workflows/android.yml chạy `./gradlew test assembleDebug` " +
            "mỗi khi push code.",
        hints = listOf("actions/checkout", "actions/setup-java", "./gradlew bundleRelease")
    ),
    RoadmapTopic(
        id = 25,
        level = NANG_CAO,
        title = "Bảo mật ứng dụng",
        summary = "Keystore ký app, mã hoá dữ liệu nhạy cảm, ProGuard/R8.",
        task = "Bật isMinifyEnabled = true cho bản release, thử dùng EncryptedSharedPreferences " +
            "để lưu 1 token giả lập.",
        hints = listOf("androidx.security:security-crypto", "signingConfigs", "R8 shrinking")
    ),
    RoadmapTopic(
        id = 200,
        level = NANG_CAO,
        title = "Mini-project: App Weather",
        summary = "Ráp toàn bộ Nâng cao thành 1 app hoàn chỉnh, có kiến trúc rõ ràng và test.",
        task = "Tạo package `project.weather`. Yêu cầu: gọi API thời tiết thật qua Retrofit " +
            "(Bài 11), hiển thị icon thời tiết bằng Coil (Bài 13), toàn bộ dependency " +
            "(Repository, ApiService) inject bằng Hilt (Bài 16), tổ chức theo Clean " +
            "Architecture 3 tầng data/domain/presentation (Bài 17), dùng WorkManager để " +
            "tự làm mới dữ liệu định kỳ (Bài 18), viết ít nhất 1 Unit Test cho ViewModel " +
            "và 1 UI Test cho màn hình chính (Bài 20), và build bản release có bật R8 " +
            "(Bài 25). Không tick hoàn thành nếu thiếu kiến trúc 3 tầng hoặc chưa có test.",
        hints = listOf(
            "domain/UseCase không phụ thuộc Android SDK",
            "data/Repository implement domain/RepositoryInterface",
            "@HiltViewModel + @Inject constructor cho Repository",
            "CoroutineWorker gọi lại use case, không gọi thẳng API",
            "MockK/fake Repository khi test ViewModel, không gọi API thật trong test"
        ),
        isMiniProject = true
    )
)
