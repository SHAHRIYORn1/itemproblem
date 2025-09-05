package com.example.sqllite.database

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.sqllite.MenyuActivity
import com.example.sqllite.R
import com.example.sqllite.databinding.ActivityParolBinding

class ParolActivity : AppCompatActivity() {
    lateinit var binding: ActivityParolBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        binding = ActivityParolBinding.inflate(layoutInflater)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)


     binding.kirishbtn.setOnClickListener {
         val login = binding.edtLogin.text.toString()
         val parol = binding.edtParol.text.toString()
         if (login == "shahriyor" && parol == "2012"){
             val intent = Intent(this, MenyuActivity::class.java)
             startActivity(intent)
         }else{
             Toast.makeText(this, "login yoki parol Xato", Toast.LENGTH_SHORT).show()
         }
         finish()
          }


    }
}