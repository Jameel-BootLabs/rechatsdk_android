package com.example.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ui.screen.ChatHistoryScreen
import com.example.ui.screen.ChatView
import com.example.ui.screen.HomeScreen
import com.example.ui.theme.REChatTheme
import java.net.URLDecoder
import java.net.URLEncoder

/**
 * Top-level navigation graph for the RE Chat SDK.
 * Wraps all screens in [REChatTheme] and handles route transitions.
 *
 * Routes:
 * - "home" → HomeScreen
 * - "history" → ChatHistoryScreen
 * - "chat/{title}/{subtitle}?query={query}" → ChatView
 */
@Composable
fun AppNavigation() {
    REChatTheme {
        val navController = rememberNavController()

        NavHost(
            navController = navController,
            startDestination = "home"
        ) {
            // Home Screen
            composable("home") {
                HomeScreen(
                    onNavigateToChatHistory = {
                        navController.navigate("history")
                    },
                    onNavigateToChat = { query, bike ->
                        val encodedTitle = URLEncoder.encode(query, "UTF-8")
                        val encodedBike = URLEncoder.encode(bike, "UTF-8")
                        val encodedQuery = URLEncoder.encode(query, "UTF-8")
                        navController.navigate("chat/$encodedTitle/$encodedBike?query=$encodedQuery")
                    }
                )
            }

            // Chat History Screen
            composable("history") {
                ChatHistoryScreen(
                    onBackPressed = { navController.popBackStack() },
                    onNewChatPressed = {
                        navController.navigate("home") {
                            popUpTo("home") { inclusive = true }
                        }
                    },
                    onChatSelected = { title, bikeName ->
                        val encodedTitle = URLEncoder.encode(title, "UTF-8")
                        val encodedBike = URLEncoder.encode(bikeName, "UTF-8")
                        navController.navigate("chat/$encodedTitle/$encodedBike")
                    }
                )
            }

            // Chat View Screen
            composable(
                route = "chat/{title}/{subtitle}?query={query}",
                arguments = listOf(
                    navArgument("title") { type = NavType.StringType },
                    navArgument("subtitle") { type = NavType.StringType },
                    navArgument("query") {
                        type = NavType.StringType
                        defaultValue = ""
                    }
                )
            ) { backStackEntry ->
                val title = URLDecoder.decode(
                    backStackEntry.arguments?.getString("title") ?: "", "UTF-8"
                )
                val subtitle = URLDecoder.decode(
                    backStackEntry.arguments?.getString("subtitle") ?: "", "UTF-8"
                )
                val query = URLDecoder.decode(
                    backStackEntry.arguments?.getString("query") ?: "", "UTF-8"
                )

                ChatView(
                    title = title,
                    subtitle = subtitle,
                    initialQuery = query,
                    onBackPressed = { navController.popBackStack() },
                    onNewChatPressed = {
                        navController.navigate("home") {
                            popUpTo("home") { inclusive = true }
                        }
                    }
                )
            }
        }
    }
}
