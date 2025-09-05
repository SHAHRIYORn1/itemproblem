package com.example.sqllite

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.sqllite.databinding.ActivityMenyuBinding

class MenyuActivity : AppCompatActivity() {
    lateinit var binding: ActivityMenyuBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        binding = ActivityMenyuBinding.inflate(layoutInflater)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)


        binding.menu1.setOnClickListener {
            var intent = Intent(this, TanlashActivity::class.java)
            startActivity(intent)
        }
        binding.menu2.setOnClickListener {
            var intent = Intent(this, TanlashActivity::class.java)
            startActivity(intent)
        }
        binding.menu3.setOnClickListener {
            var intent = Intent(this, TanlashActivity::class.java)
            startActivity(intent)
        }
        binding.menu4.setOnClickListener {
            var intent = Intent(this, TanlashActivity::class.java)
            startActivity(intent)
        }

    }
}