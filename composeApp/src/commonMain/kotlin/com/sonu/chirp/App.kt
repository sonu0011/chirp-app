package com.sonu.chirp

import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import com.sonu.chirp.navigation.DeepLinkListener
import com.sonu.chirp.navigation.NavigationRoot
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    val navController = rememberNavController()
    DeepLinkListener(navController)
    NavigationRoot(navController)
}