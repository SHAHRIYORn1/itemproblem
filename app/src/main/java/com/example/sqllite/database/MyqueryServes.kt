package com.example.sqllite.database

import androidx.room.Dao
import androidx.room.Query

@Dao
interface MyqueryServes {
    @Query("insert into student (ism,familya,manzil,kurs) VALUES (:ismS, :familyaS, :manzilS, :kurs)  ")
    fun adduser(ismS: String,familyaS:String,manzilS:String,kurs:Int)

    @Query("select ism from STUDENT")
    fun ismalluser():List<String>




    @Query("select * from  student")
    fun GetAllStudent(): List<StudentModel>



}