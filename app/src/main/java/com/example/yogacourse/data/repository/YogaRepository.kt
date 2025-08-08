package com.example.yogacourse.data.repository

import com.example.yogacourse.data.local.YogaDao
import com.example.yogacourse.data.model.YogaEntity
import com.example.yogacourse.data.firebase.FirebaseSyncService
import com.example.yogacourse.presentation.utils.DayOfWeek
import kotlin.text.insert

class YogaRepository(
    private val dao: YogaDao,
    private val firebaseSync: FirebaseSyncService = FirebaseSyncService
) : IYogaRepository {
    override suspend fun getAllCourses(): List<YogaEntity> {
        return dao.getAll()
    }

    override suspend fun getCourseById(id: Int): YogaEntity {
        return dao.getCourseById(id)
    }

    override suspend fun findByDay(dayOfWeek: DayOfWeek): YogaEntity? {
        return dao.findByDay(dayOfWeek)
    }

    override suspend fun insert(course: YogaEntity): Long {
        val id = dao.insert(course)
        firebaseSync.addCourse(course)
        return id
    }

    override suspend fun insertAll(courses: List<YogaEntity>) {
        courses.forEach { dao.insert(it) }
    }

    override suspend fun update(course: YogaEntity) {
        dao.update(course)

        firebaseSync.updateCourse(course)
    }

    override suspend fun delete(course: YogaEntity) {
        dao.delete(course)

        firebaseSync.deleteCourse(course.id)
    }
}
