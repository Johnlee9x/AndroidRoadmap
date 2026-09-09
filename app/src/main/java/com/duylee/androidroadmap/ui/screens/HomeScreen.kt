package com.duylee.androidroadmap.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.duylee.androidroadmap.data.Level
import com.duylee.androidroadmap.data.RoadmapTopic
import com.duylee.androidroadmap.data.roadmapTopics

/**
 * Tiến độ chỉ được lưu tạm trong bộ nhớ (mất khi thoát app hẳn).
 * Muốn lưu lâu dài qua các lần mở app? Đó chính là Bài 12 (DataStore) trong roadmap!
 */
private val progressSaver = listSaver<MutableSet<Int>, Int>(
    save = { it.toList() },
    restore = { it.toMutableSet() }
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(onTopicClick: (RoadmapTopic) -> Unit) {
    var completed by rememberSaveable(stateSaver = progressSaver) { mutableStateOf(mutableSetOf<Int>()) }
    val progress = remember(completed.size) { completed.size / roadmapTopics.size.toFloat() }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Roadmap Android Native") })
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Tiến độ: ${completed.size}/${roadmapTopics.size}",
                    fontWeight = FontWeight.Bold
                )
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp)
                )
            }

            LazyColumn(contentPadding = PaddingValues(bottom = 24.dp)) {
                Level.entries.forEach { level ->
                    val topicsInLevel = roadmapTopics.filter { it.level == level }
                    item {
                        Text(
                            text = level.label,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                        )
                    }
                    items(topicsInLevel, key = { it.id }) { topic ->
                        TopicRow(
                            topic = topic,
                            isDone = completed.contains(topic.id),
                            onToggleDone = {
                                completed = completed.toMutableSet().apply {
                                    if (contains(topic.id)) remove(topic.id) else add(topic.id)
                                }
                            },
                            onClick = { onTopicClick(topic) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TopicRow(
    topic: RoadmapTopic,
    isDone: Boolean,
    onToggleDone: () -> Unit,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 8.dp)
            ) {
                val label = if (topic.isMiniProject) "🎯 ${topic.title}" else "Bài ${topic.id}: ${topic.title}"
                Text(text = label, fontWeight = FontWeight.SemiBold)
                Text(text = topic.summary)
            }
            Checkbox(checked = isDone, onCheckedChange = { onToggleDone() })
        }
    }
}
