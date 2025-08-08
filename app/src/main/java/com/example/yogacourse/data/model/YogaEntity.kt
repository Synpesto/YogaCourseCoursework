package com.example.yogacourse.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.yogacourse.presentation.utils.DayOfWeek

@Entity(tableName = "YogaCourse")
data class YogaEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val dayOfWeek: DayOfWeek,
    val time: String?,
    val capacity: Int,
    val duration: Int,
    val price: Double,
    val type: String?,
    val description: String?
)
