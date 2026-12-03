package de.felixbuecher.bonusfirebaseb29.ui.chatDetail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import de.felixbuecher.bonusfirebaseb29.domain.model.Message
import de.felixbuecher.bonusfirebaseb29.ui.theme.MessageOther
import de.felixbuecher.bonusfirebaseb29.ui.theme.MessageSelf
import java.util.UUID
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
@Composable
fun MessageItem(
    message: Message,
    currentUserId: String
) {
    val isOwnMessage = message.sender == currentUserId
    val horizontalArrangement = if(isOwnMessage) Arrangement.End else Arrangement.Start
    val horizontalAlignment = if(isOwnMessage) Alignment.Start else Alignment.End
    val messageColor = if (isOwnMessage) MessageSelf else MessageOther
    val messageShape = if (isOwnMessage) RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp, bottomStart = 16.dp)
    else RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp, bottomEnd = 16.dp)

    Row(
        Modifier.fillMaxWidth(),
        horizontalArrangement = horizontalArrangement
    ) {
        Card(
            shape = messageShape,
            modifier = Modifier.widthIn(max = 240.dp),
            colors = CardDefaults.cardColors(
                containerColor = messageColor
            )
        ) {
            Column(
                Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(5.dp),
                horizontalAlignment
            ) {
                Text(
                    text = message.content,
                    fontSize = 16.sp
                )
                Text(
                    text = message.timestamp.toString(),
                    fontSize = 11.sp
                )
            }
        }
    }
}

@OptIn(ExperimentalTime::class)
@Preview(showSystemUi = true)
@Composable
fun MessageItemPreview() {
    Column(Modifier.fillMaxSize().wrapContentSize().padding(20.dp)) {
        MessageItem(
            Message(
                content = "Hallo a sfa fa sdas dihfo ahwoiaoksfhkasf lkas flkash flkashf lkasfl kalks fhalks fhlkawhlkw ahlkdpwp q",
                sender = "1",
                id = UUID.randomUUID().toString(),
                timestamp = Clock.System.now()
            ),
            currentUserId = "2"
        )
    }
}