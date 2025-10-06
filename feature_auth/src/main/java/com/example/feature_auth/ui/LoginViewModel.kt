package com.example.feature_auth.ui

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor() : ViewModel() {
    val email = MutableStateFlow("")
    val password = MutableStateFlow("")
    val isLoginButtonEnabled = combine(email, password) { email, password ->
        val isEmailValid = Patterns.EMAIL_ADDRESS.matcher(email).matches()
        val isPasswordNotEmpty = password.isNotBlank()
        isEmailValid && isPasswordNotEmpty
    }
    private val _events = MutableSharedFlow<LoginEvent>()
    val events = _events.asSharedFlow()

    fun onLoginClicked() {
        viewModelScope.launch {
            _events.emit(LoginEvent.NavigateToMain)
        }
    }

    fun onVkClicked() {
        viewModelScope.launch {
            _events.emit(LoginEvent.OpenUrl("https://vk.com"))
        }
    }

    fun onOkClicked() {
        viewModelScope.launch {
            _events.emit(LoginEvent.OpenUrl("https://ok.ru"))
        }
    }
}

