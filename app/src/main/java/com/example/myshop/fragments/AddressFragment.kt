package com.example.myshop.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.myshop.R
import com.example.myshop.databinding.FragmentAddressBinding

class AddressFragment : Fragment() {
    private var _binding: FragmentAddressBinding? = null

    private val binding get() = _binding!! // Definisikan getter non-null untuk binding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentAddressBinding.inflate(inflater, container, false)
        return _binding!!.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        with(binding) {
            val provinces = resources.getStringArray(R.array.provinces)
            //Kalau kamu menulis R.layout.simple_spinner_item (tanpa android.), maka Gradle akan mencari file res/layout/simple_spinner_item.xml di project-mu
            // adapter untuk menampilkan menu dropdown provinsi di spinner
            val adapterProvinces =
                ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, provinces)
            adapterProvinces.setDropDownViewResource(android.R.layout.simple_spinner_item)
            spinnerProvinces.adapter = adapterProvinces

            //Navigasi untuk kembali ke fragment sebelumnya setelah mengatur alamat pada fragment address
            binding.btnDone.setOnClickListener {
                findNavController().previousBackStackEntry
                    ?.savedStateHandle
                    ?.set("address", binding.spinnerProvinces.selectedItem.toString())
                findNavController().navigateUp()

            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
