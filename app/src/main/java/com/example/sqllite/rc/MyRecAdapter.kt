package com.example.sqllite.rc

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.sqllite.database.StudentModel
import com.example.sqllite.databinding.ItemRecBinding

class MyRecAdapter(var list: List<StudentModel>, var onClickImagePlus :    (StudentModel)->Unit ,var onClickImageMinus: (StudentModel) -> Unit,var salom :(StudentModel) ->Unit) : RecyclerView.Adapter<MyRecAdapter.VH>() {
    inner class VH(var item:ItemRecBinding):RecyclerView.ViewHolder(item.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {

        return VH(ItemRecBinding.inflate(LayoutInflater.from(parent.context),parent,false))
    }

    override fun getItemCount(): Int {
        return list.size
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        holder.item.itemid.text=list[position].ism

        holder.item.plusid.setOnClickListener{
        onClickImagePlus.invoke(list[position])
        }
        holder.item.minusid.setOnClickListener{
            onClickImageMinus.invoke(list[position])
        }

        holder.item.btnClick.setOnClickListener{
            salom.invoke(list[position])
        }
    }
}