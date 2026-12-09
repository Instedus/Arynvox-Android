package com.example.arynvox.data.local

import Entities.ChatDao
import Entities.ChatEntity
import Entities.MessageDao
import Entities.MessageEntity
import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [MessageEntity::class, ChatEntity::class], version = 1, exportSchema = false)
abstract class ArynvoxDatabase : RoomDatabase() {
    abstract fun messageDao(): MessageDao

    abstract fun chatDao() : ChatDao

    companion object {
        @Volatile
        private var instance: ArynvoxDatabase? = null

        fun getInstance(context: Context): ArynvoxDatabase =
            instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    ArynvoxDatabase::class.java,
                    "arynvox.db"
                ).build().also { instance = it }
            }
    }
}
