package com.example.yogacourse.data.firebase

import com.example.yogacourse.data.model.ClassInstanceEntity
import com.example.yogacourse.data.model.YogaEntity
import com.google.firebase.database.FirebaseDatabase

object FirebaseSyncService {
    private val database = FirebaseDatabase.getInstance()

    // Class Instance
    fun addInstance(instance: ClassInstanceEntity) {
        val ref = database.getReference("class_instances").child(instance.id.toString())
        ref.setValue(instance)
    }

    fun updateInstance(instance: ClassInstanceEntity) {
        val ref = database.getReference("class_instances").child(instance.id.toString())
        ref.setValue(instance)
    }

    fun deleteInstance(instanceId: Int) {
        val ref = database.getReference("class_instances").child(instanceId.toString())
        ref.removeValue()
    }
    // Yoga Course

    fun addCourse(course: YogaEntity) {
        val ref = database.getReference("yoga_courses").child(course.id.toString())
        ref.setValue(course)
    }

    fun updateCourse(course: YogaEntity) {
        val ref = database.getReference("yoga_courses").child(course.id.toString())
        ref.setValue(course)
    }

    fun deleteCourse(courseId: Int) {
        val ref = database.getReference("yoga_courses").child(courseId.toString())
        ref.removeValue()
    }
}
