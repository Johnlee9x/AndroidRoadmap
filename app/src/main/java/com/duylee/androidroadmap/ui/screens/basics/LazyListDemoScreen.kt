package com.duylee.androidroadmap.ui.screens.basics

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Demo cho Bài 7: Danh sách với LazyColumn.
 *
 * Bấm vào một dòng để xoá nó khỏi danh sách — đây chính là bài tập của Bài 7,
 * đã được làm mẫu sẵn để bạn tham khảo cách dùng mutableStateListOf + key.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LazyListDemoScreen(onBack: () -> Unit) {
    val items = remember {
        mutableStateListOf(*(1..30).map { "Mục thứ $it" }.toTypedArray())
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Demo: LazyColumn (bấm để xoá)") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Quay lại")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding)) {
            items(items = items, key = { it }) { item ->
                Text(
                    text = item,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { items.remove(item) }
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                        .padding(16.dp)
                )
            }
        }
    }
}
