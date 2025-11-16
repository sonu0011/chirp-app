package com.sonu.auth.presentation.login

sealed interface LoginEvent {
    data object Success : LoginEvent
}