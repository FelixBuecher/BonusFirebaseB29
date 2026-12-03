package de.felixbuecher.bonusfirebaseb29.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import de.felixbuecher.bonusfirebaseb29.ui.chatDetail.ChatDetailScreen
import de.felixbuecher.bonusfirebaseb29.ui.chatList.ChatListScreen
import kotlinx.serialization.Serializable

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    Scaffold { innerPadding ->
        NavHost(
            navController,
            modifier = Modifier.padding(innerPadding),
            startDestination = Route.ChatList
        ) {
            composable<Route.ChatList> {
                ChatListScreen() {
                    navController.navigate(
                        Route.ChatDetail(
                            it.id
                        )
                    )
                }
            }
            composable<Route.ChatDetail> {
                ChatDetailScreen()
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun AppNavigationPreview() {
    AppNavigation()
}

@Serializable
sealed interface Route {
    @Serializable
    object ChatList: Route

    @Serializable
    data class ChatDetail(
        val chatId: String
    ): Route
}