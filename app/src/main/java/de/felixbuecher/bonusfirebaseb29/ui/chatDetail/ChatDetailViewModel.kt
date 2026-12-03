package de.felixbuecher.bonusfirebaseb29.ui.chatDetail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import de.felixbuecher.bonusfirebaseb29.domain.repository.ChatRepository
import de.felixbuecher.bonusfirebaseb29.domain.repository.MessageRepository
import de.felixbuecher.bonusfirebaseb29.domain.repository.UserRepository
import de.felixbuecher.bonusfirebaseb29.ui.Route
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ChatDetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val messageRepo: MessageRepository,
    private val appUserRepo: UserRepository
): ViewModel() {

    private val _messageText = MutableStateFlow("")
    val messageText = _messageText.asStateFlow()

    val user = appUserRepo.getCurrentUser().stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(),
        null
    )

    private val params = savedStateHandle.toRoute<Route.ChatDetail>()
    private val chatId = params.chatId

    val messages = messageRepo.getMessagesForChat(chatId)
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(),
                listOf()
            )

    fun sendMessage() {
        viewModelScope.launch {
            messageRepo.sendMessage(
                _messageText.value,
                chatId
            ).onSuccess {
                _messageText.update { "" }
            }
        }
    }

    fun onMessageTextChange(newMessageText: String) {
        _messageText.update { newMessageText }
    }
}