package com.example.feature_courses.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.remote.model.Course
import com.example.data.repository.CoursesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val coursesRepository: CoursesRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<CoursesUiState>(CoursesUiState.Loading)
    val uiState = _uiState.asStateFlow()

    private var isSortedDescending = true
    private var originalCourses: List<Course> = emptyList()

    init {
        loadCourses()
    }

    private fun loadCourses() {
        viewModelScope.launch {
            _uiState.value = CoursesUiState.Loading
            try {
                val courses = coursesRepository.getAllCourses()
                originalCourses = courses
                sortCourses()
            } catch (e: Exception) {
                _uiState.value = CoursesUiState.Error("Ошибка загрузки: ${e.message}")
            }
        }
    }

    fun onFavoriteClicked(course: Course) {
        viewModelScope.launch {
            coursesRepository.toggleFavoriteStatus(course.id)
            val updatedList = originalCourses.map {
                if (it.id == course.id) it.copy(hasLike = !it.hasLike) else it
            }
            originalCourses = updatedList
            sortCourses()
        }
    }

    fun sortCourses() {
        val sortedList = if (isSortedDescending) {
            originalCourses.sortedByDescending { it.publishDate }
        } else {
            originalCourses.sortedBy { it.publishDate }
        }
        _uiState.value = CoursesUiState.Success(sortedList)
        isSortedDescending = !isSortedDescending
    }
}