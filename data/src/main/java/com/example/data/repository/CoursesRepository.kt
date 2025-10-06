package com.example.data.repository

import com.example.data.local.CoursesDao
import com.example.data.local.entity.FavoriteCourseEntity
import com.example.data.remote.ApiService
import com.example.data.remote.model.Course
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

interface CoursesRepository {
    suspend fun getAllCourses(): List<Course>
    suspend fun toggleFavoriteStatus(courseId: String)
    fun getFavoriteCourses(): Flow<List<Course>>
}

@Singleton
class CoursesRepositoryImpl @Inject constructor(
    private val apiService: ApiService,
    private val coursesDao: CoursesDao
) : CoursesRepository {
    override suspend fun getAllCourses(): List<Course> {
        return withContext(Dispatchers.IO) {
            val favoriteIds = coursesDao.getFavoriteIds().first().map { it.id }.toSet()
            val remoteCourses = apiService.getCourses().courses
            remoteCourses.forEach { course ->
                course.hasLike = course.id in favoriteIds
            }
            remoteCourses
        }
    }

    override suspend fun toggleFavoriteStatus(courseId: String) {
        withContext(Dispatchers.IO) {
            if (coursesDao.isFavorite(courseId)) {
                coursesDao.removeFavorite(courseId)
            } else {
                coursesDao.addFavorite(FavoriteCourseEntity(id = courseId))
            }
        }
    }

    override fun getFavoriteCourses(): Flow<List<Course>> {
        return coursesDao.getFavoriteIds().map { favoriteEntities ->
            val favoriteIds = favoriteEntities.map { it.id }.toSet()
            if (favoriteIds.isEmpty()) {
                emptyList()
            } else {
                val allCourses = apiService.getCourses().courses
                allCourses.filter { course -> course.id in favoriteIds }
                    .onEach { course -> course.hasLike = true }
            }
        }
    }
}