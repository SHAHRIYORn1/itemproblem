package com.example.sqllite.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [StudentModel::class], version = 1, exportSchema = true)
abstract class Appdatabase : RoomDatabase() {
    abstract fun getdbb():MyqueryServes
    companion object{
        fun getDb(context: Context): Appdatabase {
            return Room.databaseBuilder(context,Appdatabase::class.java, "my.db").allowMainThreadQueries().build()
        }
    }
}