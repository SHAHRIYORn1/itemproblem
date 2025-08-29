package com.example.sqllite

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.sqllite.database.Appdatabase
import com.example.sqllite.databinding.ActivityMainBinding
import com.example.sqllite.databinding.ActivityStudent2Binding

class StudentActivity2 : AppCompatActivity() {
    lateinit var binding: ActivityStudent2Binding
    override fun onCreate(savedInstanceState: Bundle?) {
        binding = ActivityStudent2Binding.inflate(layoutInflater)
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        val db = Appdatabase.getDb(this).getdbb()

    binding.saqlashid.setOnClickListener{
        val ism = binding.ismid.text.toString().trim()
        val familiya = binding.familyaid.text.toString().trim()
        val manzil = binding.manzilid.text.toString().trim()
        val kurs = binding.kursid.text.toString().trim()
        db.adduser(ismS = ism, familyaS = familiya, manzilS = manzil, kurs = kurs.toInt())
        finish()
    }
    }
}