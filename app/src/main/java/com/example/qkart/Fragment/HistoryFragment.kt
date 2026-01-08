package com.example.qkart

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HistoryFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_history, container, false)

        val names = listOf("Burger", "Pasta", "Chicken Curry", "Noodles", "Coffee")
        val prices = listOf("150", "180", "100", "160", "90")
        val images = listOf(
            R.drawable.burger, R.drawable.pasta,
            R.drawable.chicken_curry, R.drawable.noodles, R.drawable.coffee
        )

        val rv = view.findViewById<RecyclerView>(R.id.historyRecyclerView)
        rv.layoutManager = LinearLayoutManager(requireContext())
        rv.adapter = HistoryAdapter(names, prices, images)

        return view
    }
}