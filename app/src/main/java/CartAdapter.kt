package com.example.qkart

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CartAdapter(
    private val cartItems: MutableList<String>,
    private val cartPrices: MutableList<String>,
    private val cartImages: MutableList<Int>
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.cart_item, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        holder.name.text = cartItems[position]
        holder.price.text = "₹${cartPrices[position]}"
        holder.image.setImageResource(cartImages[position])

        // Logic to remove item when minus button is clicked
        holder.deleteBtn.setOnClickListener {
            val currentPosition = holder.adapterPosition
            if (currentPosition != RecyclerView.NO_POSITION) {
                cartItems.removeAt(currentPosition)
                cartPrices.removeAt(currentPosition)
                cartImages.removeAt(currentPosition)

                // Notify the adapter that an item was removed to trigger animation
                notifyItemRemoved(currentPosition)
                notifyItemRangeChanged(currentPosition, cartItems.size)
            }
        }
    }

    override fun getItemCount(): Int = cartItems.size

    class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val name: TextView = itemView.findViewById(R.id.cartItemName)
        val price: TextView = itemView.findViewById(R.id.cartItemPrice)
        val image: ImageView = itemView.findViewById(R.id.cartImage)
        // Ensure you have a button with id 'minusBtn' in your cart_item.xml
        val deleteBtn: View = itemView.findViewById(R.id.minusBtn)
    }
}