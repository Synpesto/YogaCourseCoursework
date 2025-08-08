package com.example.yogacourse.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.yogacourse.data.model.ClassInstanceEntity
import com.example.yogacourse.data.model.YogaEntity

@Database(entities = [YogaEntity::class, ClassInstanceEntity::class], version = 1)
abstract class YogaDatabase : RoomDatabase() {

    abstract fun yogaDao(): YogaDao
    abstract fun classInstanceDao(): ClassInstanceDao

    companion object {
        @Volatile
        private var INSTANCE: YogaDatabase? = null

        fun getInstance(context: Context): YogaDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    YogaDatabase::class.java,
                    "yoga_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
