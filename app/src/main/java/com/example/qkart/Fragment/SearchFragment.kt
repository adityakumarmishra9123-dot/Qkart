package com.example.qkart

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.SearchView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class SearchFragment : Fragment() {

    private lateinit var adapter: SearchAdapter
    private val allNames = mutableListOf("Chicken Curry", "Burger", "Pizza", "Dosa", "Pasta", "Shake")
    private val allPrices = mutableListOf("100", "150", "200", "80", "180", "120")
    private val allImages = mutableListOf(R.drawable.chicken_curry, R.drawable.burger, R.drawable.pizza, R.drawable.dosa, R.drawable.pasta, R.drawable.shake)

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.fragment_search, container, false)

        val rv = view.findViewById<RecyclerView>(R.id.searchRecyclerView)
        val searchView = view.findViewById<SearchView>(R.id.searchView)

        adapter = SearchAdapter(allNames.toMutableList(), allPrices.toMutableList(), allImages.toMutableList())
        rv.layoutManager = LinearLayoutManager(requireContext())
        rv.adapter = adapter

        // Search logic
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean = false

            override fun onQueryTextChange(newText: String?): Boolean {
                filter(newText)
                return true
            }
        })

        return view
    }

    private fun filter(text: String?) {
        val filteredNames = mutableListOf<String>()
        val filteredPrices = mutableListOf<String>()
        val filteredImages = mutableListOf<Int>()

        for (i in allNames.indices) {
            if (allNames[i].lowercase().contains(text?.lowercase() ?: "")) {
                filteredNames.add(allNames[i])
                filteredPrices.add(allPrices[i])
                filteredImages.add(allImages[i])
            }
        }
        adapter.filterList(filteredNames, filteredPrices, filteredImages)
    }
}