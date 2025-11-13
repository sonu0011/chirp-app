package com.sonu.core.domain.auth

import com.sonu.core.domain.util.DataError
import com.sonu.core.domain.util.EmptyResult

interface AuthService {
    suspend fun register(
        email: String,
        username: String,
        password: String
    ): EmptyResult<DataError.Remote>
}