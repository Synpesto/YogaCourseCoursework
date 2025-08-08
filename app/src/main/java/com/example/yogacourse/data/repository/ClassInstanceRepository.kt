package com.example.yogacourse.data.repository

import com.example.yogacourse.data.local.ClassInstanceDao
import com.example.yogacourse.data.model.ClassInstanceEntity
import com.example.yogacourse.data.firebase.FirebaseSyncService

class ClassInstanceRepository(
    private val dao: ClassInstanceDao,
    private val firebaseSync: FirebaseSyncService = FirebaseSyncService
) {

    suspend fun insert(instance: ClassInstanceEntity) {
        // Save to local database first
        dao.insert(instance)

        // Then sync to Firebase automatically
        firebaseSync.addInstance(instance)
    }

    suspend fun update(instance: ClassInstanceEntity) {
        // Update local database first
        dao.update(instance)

        // Then sync to Firebase automatically
        firebaseSync.updateInstance(instance)
    }

    suspend fun delete(instance: ClassInstanceEntity) {
        // Delete from local database first
        dao.delete(instance)

        // Then delete from Firebase automatically
        firebaseSync.deleteInstance(instance.id)
    }

    suspend fun getInstancesForCourse(courseId: Int): List<ClassInstanceEntity> {
        return dao.getInstancesForCourse(courseId)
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
