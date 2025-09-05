package com.example.sqllite

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import com.example.sqllite.database.MyModel
import com.example.sqllite.databinding.ActivityUzerBinding
import com.example.sqllite.rc.MyRecAdapter2

class UzerActivity : AppCompatActivity() {
    private lateinit var binding: ActivityUzerBinding

    private lateinit var adpter: MyRecAdapter2

    private var carList= ArrayList<MyModel>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding=ActivityUzerBinding.inflate(layoutInflater)
        setContentView(binding.root)


        loadData()


        binding.recView2.layoutManager= GridLayoutManager(this,1)
        binding.recView2.adapter=adpter
    }

    private fun loadData() {
        carList.add(
            MyModel("Shahriyor")
        )
    }
}