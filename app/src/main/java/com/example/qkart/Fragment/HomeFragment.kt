package com.example.qkart

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HomeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflates the fragment_home.xml layout you already created
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        // If you have a RecyclerView for the food list in your home fragment:
        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerView)

        // Setup your food data and adapter here (similar to how you did in MainActivity)
        // recyclerView.layoutManager = LinearLayoutManager(requireContext())
        // recyclerView.adapter = FoodAdapter(foodList)

        return view
    }
}