package de.felixbuecher.bonusfirebaseb29.ui.chatList

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import de.felixbuecher.bonusfirebaseb29.domain.repository.AuthRepository
import de.felixbuecher.bonusfirebaseb29.domain.repository.ChatRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ChatListViewModel(
    private val chatRepo: ChatRepository,
    private val authRepo: AuthRepository
): ViewModel() {

    val chats = chatRepo.getChats()
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(),
                listOf()
            )

    fun createNewChat() {
        val name = "Testchat"
        viewModelScope.launch {
            chatRepo.createChat(name, listOf())
        }
    }

    fun logout() {
        viewModelScope.launch {
            authRepo.logout()
        }
    }
}