package com.duylee.androidroadmap.data

enum class Level(val label: String) {
    CO_BAN("Cơ bản"),
    TRUNG_CAP("Trung cấp"),
    NANG_CAO("Nâng cao")
}

/**
 * Một chủ đề trong lộ trình. [demoRoute] khác null nếu chủ đề đã có sẵn
 * một màn hình demo mẫu trong project để tham khảo; nếu null thì đây là
 * bài tập bạn tự viết code (xem gợi ý trong TopicDetailScreen).
 */
data class RoadmapTopic(
    val id: Int,
    val level: Level,
    val title: String,
    val summary: String,
    val task: String,
    val hints: List<String>,
    val demoRoute: String? = null,
    /**
     * true nếu đây là mini-project tổng hợp (ráp nhiều bài trước đó thành 1 app hoàn chỉnh),
     * không phải một bài học đơn lẻ. Hiển thị khác biệt trên HomeScreen.
     */
    val isMiniProject: Boolean = false
)
