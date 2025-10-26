package com.example.myshop.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.myshop.databinding.FragmentHomeBinding


class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate layout dari fragment menggunakan binding
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        with(binding){
            // val "action" berfungsi untuk menyimpan informasi tentang aksi navigasi dari fragment "HomeFragment" ke "CheckOutFragment"
            val action = HomeFragmentDirections.actionHomeFragmentToCheckoutFragment(productName.text.toString())
            btnBuy.setOnClickListener {
                findNavController().navigate(action) //akan berpindah ke fragment checkout yang telah didefinisikan pada bottom_navigation.xml
            }
        }
    }
}
