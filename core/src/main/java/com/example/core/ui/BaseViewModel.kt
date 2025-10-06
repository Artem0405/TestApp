package com.example.core.ui

import androidx.lifecycle.ViewModel
import com.example.core.ui.viewBinding
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow

abstract class BaseViewModel : ViewModel() {

    protected val _error = MutableSharedFlow<String>()
    val error = _error.asSharedFlow()

    protected val _loading = MutableStateFlow(false)
    val loading = _loading.asStateFlow()
}