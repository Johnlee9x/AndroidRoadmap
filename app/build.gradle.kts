plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "com.duylee.androidroadmap"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.duylee.androidroadmap"
        minSdk = 26
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        compose = true
    }
}

dependencies {
    // ----- Nền tảng cơ bản (dùng ngay từ đầu) -----
    implementation("androidx.core:core-ktx:1.19.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.11.0")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.11.0")
    implementation("androidx.activity:activity-compose:1.13.0")

    // ----- Jetpack Compose (quản lý version qua BOM) -----
    implementation(platform("androidx.compose:compose-bom:2026.08.00"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-core")

    // Điều hướng giữa các màn hình (dùng cho Bài 6: Navigation cơ bản)
    implementation("androidx.navigation:navigation-compose:2.10.0")

    // ----- Unit test -----
    testImplementation("junit:junit:4.13.2")

    // ----- Instrumented / UI test (mở khoá dần khi tới Bài 20: Testing) -----
    androidTestImplementation("androidx.test.ext:junit:1.3.0")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.7.0")
    androidTestImplementation(platform("androidx.compose:compose-bom:2026.08.00"))
    androidTestImplementation("androidx.compose.ui:ui-test-junit4")

    debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest")

    // =====================================================================
    // CÁC THƯ VIỆN NÂNG CAO — bỏ comment dần khi bạn học tới bài tương ứng.
    // Đã ghi rõ áp dụng cho bài nào trong ROADMAP.md. Nhớ kiểm tra lại
    // phiên bản mới nhất trên https://mvnrepository.com trước khi dùng.
    // =====================================================================

    // --- Bài 8-9: ViewModel State + Coroutines/Flow ---
    // implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.9.0")

    // --- Bài 10: Room (lưu trữ dữ liệu cục bộ) ---
    // Cần thêm plugin id("com.google.devtools.ksp") ở trên và trong root build.gradle.kts
    // implementation("androidx.room:room-runtime:2.7.0")
    // implementation("androidx.room:room-ktx:2.7.0")
    // ksp("androidx.room:room-compiler:2.7.0")

    // --- Bài 11: Retrofit (gọi mạng) ---
    // implementation("com.squareup.retrofit2:retrofit:2.11.0")
    // implementation("com.squareup.retrofit2:converter-gson:2.11.0")

    // --- Bài 12: DataStore (thay SharedPreferences) ---
    // implementation("androidx.datastore:datastore-preferences:1.1.1")

    // --- Bài 13: Coil (tải & hiển thị ảnh) ---
    // implementation("io.coil-kt.coil3:coil-compose:3.0.4")

    // --- Bài 16: Hilt (Dependency Injection) ---
    // Cần thêm plugin id("com.google.dagger.hilt.android") + ksp
    // implementation("com.google.dagger:hilt-android:2.52")
    // ksp("com.google.dagger:hilt-compiler:2.52")
    // implementation("androidx.hilt:hilt-navigation-compose:1.2.0")

    // --- Bài 18: WorkManager (tác vụ nền) ---
    // implementation("androidx.work:work-runtime-ktx:2.10.0")
}
