package com.duylee.androidroadmap.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.duylee.androidroadmap.ui.screens.HomeScreen
import com.duylee.androidroadmap.ui.screens.TopicDetailScreen
import com.duylee.androidroadmap.ui.screens.basics.CounterDemoScreen
import com.duylee.androidroadmap.ui.screens.basics.LayoutsPlaygroundScreen
import com.duylee.androidroadmap.ui.screens.basics.LazyListDemoScreen

object Routes {
    const val HOME = "home"
    const val TOPIC_DETAIL = "topic/{topicId}"
    const val DEMO_COUNTER = "demo/counter"
    const val DEMO_LAYOUTS = "demo/layouts"
    const val DEMO_LAZYLIST = "demo/lazylist"

    fun topicDetail(topicId: Int) = "topic/$topicId"
}

@Composable
fun RoadmapNavHost(navController: NavHostController = rememberNavController()) {
    NavHost(navController = navController, startDestination = Routes.HOME) {
        composable(Routes.HOME) {
            HomeScreen(
                onTopicClick = { topic ->
                    navController.navigate(topic.demoRoute ?: Routes.topicDetail(topic.id))
                }
            )
        }
        composable(
            route = Routes.TOPIC_DETAIL,
            arguments = listOf(navArgument("topicId") { type = NavType.IntType })
        ) { backStackEntry ->
            val topicId = backStackEntry.arguments?.getInt("topicId") ?: -1
            TopicDetailScreen(topicId = topicId, onBack = { navController.popBackStack() })
        }
        composable(Routes.DEMO_COUNTER) {
            CounterDemoScreen(onBack = { navController.popBackStack() })
        }
        composable(Routes.DEMO_LAYOUTS) {
            LayoutsPlaygroundScreen(onBack = { navController.popBackStack() })
        }
        composable(Routes.DEMO_LAZYLIST) {
            LazyListDemoScreen(onBack = { navController.popBackStack() })
        }
    }
}
