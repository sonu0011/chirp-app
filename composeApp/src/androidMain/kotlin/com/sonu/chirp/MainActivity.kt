package com.sonu.chirp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.sonu.auth.presentation.register.RegisterRoot
import com.sonu.core.designsystem.theme.ChirpTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            ChirpTheme {
                RegisterRoot()
            }
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    App()
}