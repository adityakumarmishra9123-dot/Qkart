package com.example.qkart

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class HistoryAdapter(
    private val foodNames: List<String>,
    private val foodPrices: List<String>,
    private val foodImages: List<Int>
) : RecyclerView.Adapter<HistoryAdapter.HistoryViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HistoryViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.history_item, parent, false)
        return HistoryViewHolder(view)
    }

    override fun onBindViewHolder(holder: HistoryViewHolder, position: Int) {
        holder.name.text = foodNames[position]
        holder.price.text = "₹${foodPrices[position]}"
        holder.image.setImageResource(foodImages[position])
    }

    override fun getItemCount(): Int = foodNames.size

    class HistoryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val name: TextView = itemView.findViewById(R.id.historyFoodName)
        val price: TextView = itemView.findViewById(R.id.historyFoodPrice)
        val image: ImageView = itemView.findViewById(R.id.historyImage)
    }
}