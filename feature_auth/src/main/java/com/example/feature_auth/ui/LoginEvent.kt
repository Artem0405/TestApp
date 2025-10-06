package com.example.feature_auth.ui

sealed class LoginEvent {
    object NavigateToMain : LoginEvent()
    data class OpenUrl(val url: String) : LoginEvent()
}