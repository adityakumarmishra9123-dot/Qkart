package com.example.qkart
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.android.material.button.MaterialButton
import android.widget.TextView

class ProfileFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_profile, container, false)

        val saveBtn = view.findViewById<MaterialButton>(R.id.saveInfoBtn)
        val logoutBtn = view.findViewById<TextView>(R.id.logoutBtn)

        saveBtn.setOnClickListener {
            Toast.makeText(context, "Profile Updated!", Toast.LENGTH_SHORT).show()
        }

        logoutBtn.setOnClickListener {
            // Add your navigation logic to return to Login Activity
            Toast.makeText(context, "Logged Out", Toast.LENGTH_SHORT).show()
        }

        return view
    }
}