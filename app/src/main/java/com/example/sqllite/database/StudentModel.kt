package com.example.sqllite.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "student")
class StudentModel(
    @PrimaryKey(autoGenerate = true)
    var id : Int = 0,
    var ism : String,
    var familya : String,
    var manzil : String,
    var kurs : Int
) {
}