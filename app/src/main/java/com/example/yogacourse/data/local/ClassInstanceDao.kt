package com.example.yogacourse.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.yogacourse.data.model.ClassInstanceEntity

@Dao
interface ClassInstanceDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(instance: ClassInstanceEntity): Long
    @Update
    suspend fun update(instance: ClassInstanceEntity)
    @Delete
    suspend fun delete(instance: ClassInstanceEntity)
    @Query("SELECT * FROM ClassInstance WHERE courseId = :courseId")
    suspend fun getInstancesForCourse(courseId: Int): List<ClassInstanceEntity>
    @Query("SELECT * FROM ClassInstance WHERE teacherName LIKE :name")
    suspend fun searchByTeacher(name: String): List<ClassInstanceEntity>
    @Query("SELECT * FROM ClassInstance WHERE date = :date")
    suspend fun searchByDate(date: String): List<ClassInstanceEntity>
    @Query("SELECT * FROM ClassInstance WHERE CASE strftime('%w', date) WHEN '0' THEN 'sunday' WHEN '1' THEN 'monday' WHEN '2' THEN 'tuesday' WHEN '3' THEN 'wednesday' WHEN '4' THEN 'thursday' WHEN '5' THEN 'friday' WHEN '6' THEN 'saturday' END = :day")
    suspend fun searchByDayOfWeek(day: String): List<ClassInstanceEntity>
    @Query("SELECT * FROM ClassInstance WHERE courseId = :courseId")
    suspend fun getInstancesByCourseId(courseId: Int): List<ClassInstanceEntity>
}