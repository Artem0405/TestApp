package com.example.feature_courses.ui.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.remote.model.Course
import com.example.data.repository.CoursesRepository
import com.example.feature_courses.ui.main.CoursesUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    private val coursesRepository: CoursesRepository
) : ViewModel() {

    val favoriteCoursesState: StateFlow<CoursesUiState> =
        coursesRepository.getFavoriteCourses()
            .map<List<Course>, CoursesUiState> { courses -> CoursesUiState.Success(courses) }
            .catch { emit(CoursesUiState.Error("Ошибка загрузки избранного")) }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = CoursesUiState.Loading
            )

    fun removeFromFavorites(course: Course) {
        viewModelScope.launch {
            coursesRepository.toggleFavoriteStatus(course.id)
        }
    }
}