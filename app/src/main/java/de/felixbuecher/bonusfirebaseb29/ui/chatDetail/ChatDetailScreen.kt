package de.felixbuecher.bonusfirebaseb29.ui.chatDetail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatDetailScreen(
    chatViewModel: ChatDetailViewModel = koinViewModel()
) {
    val messages by chatViewModel.messages.collectAsState()
    val messageText by chatViewModel.messageText.collectAsState()
    val user by chatViewModel.user.collectAsState()
    val scrollState = rememberLazyListState()

    LaunchedEffect(messages.size) {
        if(messages.isNotEmpty()) {
            scrollState.animateScrollToItem(messages.size)
        }
    }

    Column(
        Modifier.fillMaxSize()
    ) {

        LazyColumn(
            modifier = Modifier.weight(1f)
                    .padding(horizontal = 20.dp),
            state = scrollState,
            verticalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            items(messages) { message ->
                MessageItem(message, user?.id ?: "")
            }
        }

        Row(
            Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = messageText,
                onValueChange = chatViewModel::onMessageTextChange,
                modifier = Modifier.weight(1f),
                maxLines = 4,
                label = { Text("Type here...") }
            )
            IconButton(chatViewModel::sendMessage) { Icon(
                Icons.Default.Send,
                "Send Message"
            ) }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun ChatDetailScreenPreview() {
    ChatDetailScreen()
}