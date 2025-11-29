package com.example.recyclerview

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class SampleAdapter(private val titles:List<String>,private val description: List<String>):
    RecyclerView.Adapter<SampleAdapter.SampleViewHolder>() {
    inner class SampleViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val title: TextView = itemView.findViewById(R.id.tvTitle)
        val description: TextView = itemView.findViewById(R.id.tvDescription)
    }
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): SampleViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item,parent,false)
        return SampleViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: SampleViewHolder,
        position: Int
    ) {
        holder.title.text = titles[position]
        holder.description.text = description[position]
    }

    override fun getItemCount(): Int=titles.size


}