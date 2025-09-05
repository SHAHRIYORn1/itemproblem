package com.example.sqllite

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.sqllite.database.ParolActivity
import com.example.sqllite.databinding.ActivityMenyuBinding
import com.example.sqllite.databinding.ActivitySignBinding

class SignActivity : AppCompatActivity() {
    lateinit var binding: ActivitySignBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        binding = ActivitySignBinding.inflate(layoutInflater)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
     binding.admin.setOnClickListener {
         var intent = Intent(this, ParolActivity::class.java)
         startActivity(intent)
     }
        binding.user.setOnClickListener {
            var intent = Intent(this, MenyuActivity::class.java)
            startActivity(intent)
        }
    }
}