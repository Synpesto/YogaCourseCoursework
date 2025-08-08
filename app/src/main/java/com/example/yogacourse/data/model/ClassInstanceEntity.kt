package com.example.yogacourse.data.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "ClassInstance",
    foreignKeys = [ForeignKey(
        entity = YogaEntity::class,
        parentColumns = ["id"],
        childColumns = ["courseId"],
        onDelete = ForeignKey.CASCADE
    )]
)
data class ClassInstanceEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val courseId: Int,
    val date: String,
    val teacherName: String,
    val comments: String? = null
)