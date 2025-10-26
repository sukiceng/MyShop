package com.example.myshop.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.myshop.databinding.FragmentCheckoutBinding


class CheckoutFragment : Fragment() {
    private var _binding: FragmentCheckoutBinding? = null
    private val binding get() = _binding!!
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCheckoutBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        with(binding){
            val args: CheckoutFragmentArgs by navArgs() //CheckOutFragment menerima data "nama produk" yang dikirimkan dari HomeFragment
            txtProductName.setText(args.productName)

            //Navigasi ke AddressFragment saat EditText diklik
            edtAddress.setOnClickListener {
                //val "action" berfungsi untuk menyimpan informasi tentang aksi navigasi dari fragment "CheckoutFragment" ke "AddressFragment"
                val action = CheckoutFragmentDirections.actionCheckoutFragmentToAddressFragment()
                findNavController().navigate(action)
            }

            findNavController().currentBackStackEntry
                ?.savedStateHandle?.let { handle ->
                    handle.getLiveData<String>("address") //Mengambil data alamat yang dipilih dari AddressFragment
                        .observe(viewLifecycleOwner) { res ->
                            edtAddress.setText(res)
                        }
                }

            btnDone.setOnClickListener {
                findNavController().navigateUp()
            }
        }
    }
}