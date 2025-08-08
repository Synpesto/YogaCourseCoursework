package com.example.yogacourse.data.repository

import com.example.yogacourse.presentation.utils.DayOfWeek
import com.example.yogacourse.data.model.YogaEntity

interface IYogaRepository {
    suspend fun getAllCourses(): List<YogaEntity>
    suspend fun getCourseById(id: Int): YogaEntity?
    suspend fun findByDay(dayOfWeek: DayOfWeek): YogaEntity?
    suspend fun insert(course: YogaEntity): Long
    suspend fun insertAll(courses: List<YogaEntity>)
    suspend fun update(course: YogaEntity)
    suspend fun delete(course: YogaEntity)
}