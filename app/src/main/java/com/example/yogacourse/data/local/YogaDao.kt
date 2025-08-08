package com.example.yogacourse.data.local
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.yogacourse.presentation.utils.DayOfWeek
import com.example.yogacourse.data.model.YogaEntity

@Dao
interface YogaDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: YogaEntity): Long

    @Delete
    suspend fun delete(item: YogaEntity)

    @Update
    suspend fun update(item: YogaEntity)

    @Query("SELECT * FROM YogaCourse")
    suspend fun getAll(): List<YogaEntity>

    @Query("SELECT * FROM YogaCourse WHERE id = :id")
    suspend fun getItemById(id: Int): YogaEntity?

    @Query("SELECT * FROM YogaCourse WHERE dayOfWeek = :dayOfWeek LIMIT 1")
    suspend fun findByDay(dayOfWeek: DayOfWeek): YogaEntity?
    @Query("SELECT * FROM YogaCourse WHERE id = :id")
    suspend fun getCourseById(id: Int): YogaEntity
}