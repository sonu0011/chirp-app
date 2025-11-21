package com.sonu.auth.presentation.reset_password

sealed interface ResetPasswordAction {
    data object OnSubmitClick : ResetPasswordAction
    data object OnTogglePasswordVisibilityClick : ResetPasswordAction
}