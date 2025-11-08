package com.sonu.chirp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform