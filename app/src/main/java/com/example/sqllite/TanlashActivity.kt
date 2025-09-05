package com.example.sqllite

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.sqllite.databinding.ActivityTanlashBinding

class TanlashActivity : AppCompatActivity() {
    lateinit var binding: ActivityTanlashBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        binding = ActivityTanlashBinding.inflate(layoutInflater)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        binding.btnryxatkorish.setOnClickListener {
            var intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
        binding.btnodmaqoshish.setOnClickListener {
            var intent = Intent(this, StudentActivity2::class.java)
            startActivity(intent)
        }

    }
}