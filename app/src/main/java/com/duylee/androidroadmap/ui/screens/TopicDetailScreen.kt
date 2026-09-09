package com.duylee.androidroadmap.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.duylee.androidroadmap.data.roadmapTopics

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopicDetailScreen(topicId: Int, onBack: () -> Unit) {
    val topic = roadmapTopics.firstOrNull { it.id == topicId }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    val text = when {
                        topic == null -> "Không tìm thấy"
                        topic.isMiniProject -> "Dự án"
                        else -> "Bài ${topic.id}"
                    }
                    Text(text)
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Quay lại")
                    }
                }
            )
        }
    ) { padding ->
        if (topic == null) return@Scaffold

        LazyColumn(modifier = Modifier.padding(padding).padding(16.dp)) {
            item {
                Text(text = topic.title, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = topic.level.label)
                Spacer(modifier = Modifier.height(16.dp))

                Text(text = "Mô tả", fontWeight = FontWeight.SemiBold)
                Text(text = topic.summary)
                Spacer(modifier = Modifier.height(16.dp))

                Text(text = "Nhiệm vụ của bạn", fontWeight = FontWeight.SemiBold)
                Text(text = topic.task)
                Spacer(modifier = Modifier.height(16.dp))

                Text(text = "Gợi ý / API cần tìm hiểu", fontWeight = FontWeight.SemiBold)
            }
            items(topic.hints) { hint ->
                Text(text = "• $hint")
            }
            item {
                Spacer(modifier = Modifier.height(24.dp))
                Text(text = "Xem thêm chi tiết trong ROADMAP.md ở thư mục gốc project.")
            }
        }
    }
}
