package com.example.yogacourse.data.repository

import com.example.yogacourse.data.local.ClassInstanceDao
import com.example.yogacourse.data.model.ClassInstanceEntity
import com.example.yogacourse.data.firebase.FirebaseSyncService
import kotlin.text.insert

class ClassInstanceRepository(
    private val dao: ClassInstanceDao,
    private val firebaseSync: FirebaseSyncService = FirebaseSyncService
) {

    suspend fun insert(instance: ClassInstanceEntity): Long {
        val id = dao.insert(instance)
        firebaseSync.addInstance(instance)
        return id
    }

    suspend fun update(instance: ClassInstanceEntity) {
        dao.update(instance)

        firebaseSync.updateInstance(instance)
    }

    suspend fun delete(instance: ClassInstanceEntity) {
        dao.delete(instance)

        firebaseSync.deleteInstance(instance.id)
    }

    suspend fun getInstancesForCourse(courseId: Int): List<ClassInstanceEntity> {
        return dao.getInstancesForCourse(courseId)
    }

    suspend fun getInstancesByCourseId(courseId: Int): List<ClassInstanceEntity> {
        return dao.getInstancesByCourseId(courseId)
    }
    suspend fun searchByTeacher(name: String): List<ClassInstanceEntity> {
        return dao.searchByTeacher(name)
    }

    suspend fun searchByDate(date: String): List<ClassInstanceEntity> {
        return dao.searchByDate(date)
    }

    suspend fun searchByDayOfWeek(day: String): List<ClassInstanceEntity> {
        return dao.searchByDayOfWeek(day)
    }
}
