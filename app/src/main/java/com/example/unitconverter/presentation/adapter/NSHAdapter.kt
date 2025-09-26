package com.example.unitconverter.presentation.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.unitconverter.domain.model.NSHPoint
import com.example.unitconverter.R

class NSHAdapter(private var points: List<NSHPoint>, private val unit: String) : // сделал в и адаптер и вьюхолдер в одном классе, так как кода мало. Есть в папке реализация отдельная
    RecyclerView.Adapter<NSHAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tempText: TextView = view.findViewById(R.id.tempText)
        val valueText: TextView = view.findViewById(R.id.valueText)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_nsh_point, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val point = points[position]
        holder.tempText.text = "%.1f °C".format(point.temperature)
        holder.valueText.text = "%.3f $unit".format(point.value)
    }

    override fun getItemCount(): Int = points.size

    fun updateData(newData: List<NSHPoint>) {
        points = newData
        notifyDataSetChanged()
    }
}