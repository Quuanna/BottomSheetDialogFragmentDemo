package com.example.bottomsheetdialogfragmentdemo

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.bottomsheetdialogfragmentdemo.databinding.ListItemDataBinding

class MyAdapter(private val list: ArrayList<String>) : RecyclerView.Adapter<MyAdapter.MyHolder>() {


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyHolder {
        val binding =
            ListItemDataBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MyHolder(binding)
    }

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(holder: MyHolder, position: Int) {
        holder.bind(list[position])
    }

    inner class MyHolder(private val view: ListItemDataBinding) :
        RecyclerView.ViewHolder(view.root) {

        fun bind(item: String) {
            view.tvTitle.text = item
        }
    }

}