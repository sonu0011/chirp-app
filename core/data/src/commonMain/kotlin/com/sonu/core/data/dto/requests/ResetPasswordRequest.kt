package com.sonu.core.data.dto.requests

data class ResetPasswordRequest(
    val newPassword: String,
    val token: String
)
