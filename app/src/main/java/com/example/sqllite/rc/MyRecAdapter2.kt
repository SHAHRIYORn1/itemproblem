package com.example.sqllite.rc

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.sqllite.database.StudentModel
import com.example.sqllite.databinding.ItemRecBinding

class MyRecAdapter2(): RecyclerView {
    inner class VH2(var item :ItemRecBinding): RecyclerView.ViewHolder(item.root)
}