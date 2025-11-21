package com.sonu.auth.presentation.di

import com.sonu.auth.presentation.email_verification.EmailVerificationViewModel
import com.sonu.auth.presentation.forgot_password.ForgotPasswordViewModel
import com.sonu.auth.presentation.login.LoginViewModel
import com.sonu.auth.presentation.register.RegisterViewModel
import com.sonu.auth.presentation.register_success.RegisterSuccessViewModel
import com.sonu.auth.presentation.reset_password.ResetPasswordViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val authPresentationModule = module {
    viewModelOf(::RegisterViewModel)
    viewModelOf(::RegisterSuccessViewModel)
    viewModelOf(::EmailVerificationViewModel)
    viewModelOf(::LoginViewModel)
    viewModelOf(::ForgotPasswordViewModel)
    viewModelOf(::ResetPasswordViewModel)
}