package com.sonu.chirp

import androidx.compose.ui.window.ComposeUIViewController
import com.sonu.auth.presentation.register.RegisterRoot

fun MainViewController() = ComposeUIViewController { RegisterRoot() }