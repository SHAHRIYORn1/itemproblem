package com.example.sqllite

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.app.Dialog
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.sqllite.database.Appdatabase
import com.example.sqllite.databinding.ActivityMainBinding
import com.example.sqllite.databinding.ActivityStudent2Binding
import com.example.sqllite.rc.MyRecAdapter

class MainActivity : AppCompatActivity() {
    lateinit var binding : ActivityMainBinding
    lateinit var recAdapter: MyRecAdapter

    @SuppressLint("SuspiciousIndentation")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.adduser.setOnClickListener {
            var intent = Intent(this, StudentActivity2::class.java)
            startActivity(intent)
        }

        try {
            val dbbbbbb = Appdatabase.getDb(this).getdbb()
            var listStudent = dbbbbbb.GetAllStudent()
            recAdapter = MyRecAdapter(
                listStudent,
                {
                    Toast.makeText(this@MainActivity, "${it.ism} BUGUN BOR", Toast.LENGTH_SHORT)
                        .show()
                },

                {
                    Toast.makeText(this@MainActivity, "${it.ism} BUGUN YOQ", Toast.LENGTH_SHORT)
                        .show()
                },
                {student->
                    onCreateDialog()
                }
            )


            binding.recsayqlid.adapter = recAdapter

        } catch (e: Exception) {


        }
    }

    override fun onStart() {
        super.onStart()
        try {
            val dbbbbbb = Appdatabase.getDb(this).getdbb()
            var listStudent = dbbbbbb.GetAllStudent()
            recAdapter = MyRecAdapter(
                listStudent, {
                    Toast.makeText(this@MainActivity, "${it.ism} BUGUN BOR", Toast.LENGTH_SHORT)
                        .show()
                },

                {plus->
                    Toast.makeText(this@MainActivity, "${plus.ism} BUGUN YOQ", Toast.LENGTH_SHORT)
                        .show()
                },
                {student->
                    onCreateDialog()
                }


            )


            binding.recsayqlid.adapter = recAdapter

        } catch (e: Exception) {

        }
    }

      private  fun onCreateDialog() {
          var dialog = AlertDialog.Builder(this).create()
          dialog.setTitle("XATOLIK")
          dialog.setMessage("Ushbu Holatda dasturga qayta kirib chiqing")
          dialog.show()


        }

    }

