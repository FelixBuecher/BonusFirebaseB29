package de.felixbuecher.bonusfirebaseb29.ui.chatList

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import de.felixbuecher.bonusfirebaseb29.domain.model.Chat
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatListScreen(
    chatListViewModel: ChatListViewModel = koinViewModel(),
    onNavigateToChat: (Chat) -> Unit
) {
    val chats by chatListViewModel.chats.collectAsState()

    Column {
        TopAppBar(
            title = {
                Text("Chats")
            },
            actions = {
                IconButton({
                    chatListViewModel.createNewChat()
                }) { Icon(Icons.Default.Add, "New Chat") }

                IconButton({
                    chatListViewModel.logout()
                }) { Icon(Icons.Default.Close, "Logout") }
            }
        )
        LazyColumn(
            Modifier.padding(horizontal = 20.dp)
        ) {
            items(chats) { chat ->
                Card(
                    Modifier.fillMaxWidth()
                            .clickable { onNavigateToChat(chat) }
                ) {
                    Text(chat.name)
                    Text(chat.lastMessage)
                }
            }
        }

    }
}

@Preview(showSystemUi = true)
@Composable
fun ChatListScreenPreview() {
    ChatListScreen() {}
}