package de.felixbuecher.bonusfirebaseb29.di

import android.app.Application
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import de.felixbuecher.bonusfirebaseb29.domain.repository.AuthRepository
import de.felixbuecher.bonusfirebaseb29.domain.repository.ChatRepository
import de.felixbuecher.bonusfirebaseb29.domain.repository.MessageRepository
import de.felixbuecher.bonusfirebaseb29.domain.repository.UserRepository
import de.felixbuecher.bonusfirebaseb29.supabase.repository.AuthRepositoryImplSupa
import de.felixbuecher.bonusfirebaseb29.supabase.repository.ChatRepositoryImplSupa
import de.felixbuecher.bonusfirebaseb29.supabase.repository.MessageRepositoryImplSupa
import de.felixbuecher.bonusfirebaseb29.supabase.repository.UserRepositoryImplSupa
import de.felixbuecher.bonusfirebaseb29.ui.auth.AuthViewModel
import de.felixbuecher.bonusfirebaseb29.ui.chatDetail.ChatDetailViewModel
import de.felixbuecher.bonusfirebaseb29.ui.chatList.ChatListViewModel
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.realtime.Realtime
import io.github.jan.supabase.storage.Storage
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

class App: Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@App)
            modules(appModules)
        }
    }
}

private val appModules = module {

    single {
        FirebaseAuth.getInstance()
    }

    single {
        FirebaseFirestore.getInstance()
    }

    single {
        // Hier am besten Url und key hinter eigener API legen oder wenigstens in der Build Datei
        // verstecken
        createSupabaseClient(
            supabaseUrl = "",
            supabaseKey = ""
          ) {
            install(Postgrest)
            install(Auth)
            install(Realtime)
            install(Storage)
        }
    }

    single<AuthRepository> {
        AuthRepositoryImplSupa(
            get()
        )
    }

    single<ChatRepository> {
        ChatRepositoryImplSupa(
            get()
        )
    }

    single<MessageRepository> {
        MessageRepositoryImplSupa(
            get()
        )
    }

    single<UserRepository> {
        UserRepositoryImplSupa(
            get()
        )
    }

    viewModelOf(::AuthViewModel)
    viewModelOf(::ChatDetailViewModel)
    viewModelOf(::ChatListViewModel)
}