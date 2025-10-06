package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.local.entity.FavoriteCourseEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CoursesDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addFavorite(course: FavoriteCourseEntity)
    @Query("DELETE FROM favorite_courses WHERE id = :courseId")
    suspend fun removeFavorite(courseId: String)
    @Query("SELECT * FROM favorite_courses")
    fun getFavoriteIds(): Flow<List<FavoriteCourseEntity>>
    @Query("SELECT EXISTS(SELECT 1 FROM favorite_courses WHERE id = :courseId LIMIT 1)")
    suspend fun isFavorite(courseId: String): Boolean
}