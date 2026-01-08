package com.example.qkart

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class SearchAdapter(
    private var foodNames: MutableList<String>,
    private var foodPrices: MutableList<String>,
    private var foodImages: MutableList<Int>
) : RecyclerView.Adapter<SearchAdapter.SearchViewHolder>() {

    // Function to update list during searching
    fun filterList(filteredNames: MutableList<String>, filteredPrices: MutableList<String>, filteredImages: MutableList<Int>) {
        this.foodNames = filteredNames
        this.foodPrices = filteredPrices
        this.foodImages = filteredImages
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SearchViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.cart_item, parent, false)
        return SearchViewHolder(view)
    }

    override fun onBindViewHolder(holder: SearchViewHolder, position: Int) {
        holder.name.text = foodNames[position]
        holder.price.text = "₹${foodPrices[position]}"
        holder.image.setImageResource(foodImages[position])
    }

    override fun getItemCount(): Int = foodNames.size

    class SearchViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val name: TextView = itemView.findViewById(R.id.cartItemName)
        val price: TextView = itemView.findViewById(R.id.cartItemPrice)
        val image: ImageView = itemView.findViewById(R.id.cartImage)
    }
}