package de.felixbuecher.bonusfirebaseb29

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import de.felixbuecher.bonusfirebaseb29.ui.AppNavigation
import de.felixbuecher.bonusfirebaseb29.ui.auth.AuthScreen
import de.felixbuecher.bonusfirebaseb29.ui.auth.AuthViewModel
import de.felixbuecher.bonusfirebaseb29.ui.theme.BonusFirebaseB29Theme
import org.koin.androidx.compose.koinViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BonusFirebaseB29Theme {
                Authwrapper()
            }
        }
    }
}

@Composable
fun Authwrapper(
    authViewModel: AuthViewModel = koinViewModel()
) {
    val isLoggedIn by authViewModel.isLoggedIn.collectAsState()
    val uiState by authViewModel.uiState.collectAsState()

    if (uiState.isLoading) {
        Column(Modifier.fillMaxSize().wrapContentSize()) {
            CircularProgressIndicator()
        }
    } else {
        if (isLoggedIn) {
            AppNavigation()
        } else {
            AuthScreen()
        }
    }
}