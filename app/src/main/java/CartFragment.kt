package com.example.qkart

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CartFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_cart, container, false)

        // Expanded Data with 10 items
        val cartNames = mutableListOf(
            "Chicken Curry", "Fresh Burger", "Cheese Pizza",
            "Masala Dosa", "Pasta Alfredo", "Chocolate Shake",
            "Club Sandwich", "French Fries", "Hakha Noodles", "Cold Coffee"
        )

        val cartPrices = mutableListOf(
            "100", "150", "200", "80", "180", "120", "110", "70", "160", "90"
        )

        val cartImages = mutableListOf(
            R.drawable.chicken_curry, R.drawable.burger, R.drawable.pizza,
            R.drawable.dosa, R.drawable.pasta, R.drawable.shake,
            R.drawable.sandwich, R.drawable.fries, R.drawable.noodles, R.drawable.coffee
        )

        val recyclerView = view.findViewById<RecyclerView>(R.id.cartRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        val adapter = CartAdapter(cartNames, cartPrices, cartImages)
        recyclerView.adapter = adapter

        return view
    }
}