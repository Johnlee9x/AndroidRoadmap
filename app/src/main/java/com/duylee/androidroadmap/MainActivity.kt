package com.duylee.androidroadmap

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.duylee.androidroadmap.navigation.RoadmapNavHost
import com.duylee.androidroadmap.ui.theme.AndroidRoadmapTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidRoadmapTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    RoadmapNavHost()
                }
            }
        }
    }
}
