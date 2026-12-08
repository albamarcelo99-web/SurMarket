package com.example.surmarket

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class FragmentCart : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(
            R.layout.fragment_cart,
            container,
            false
        )
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnBack = view.findViewById<ImageView>(R.id.IMV_FRGProductsBack)
        btnBack?.setOnClickListener {
            findNavController().navigateUp()
        }

        val productsView = view.findViewById<View>(
            R.id.INC_FRGCart_Products
        )

        configurarBotones(
            productsView,
            R.id.CV_ItemCart_Tea_Quantity
        )

        configurarBotones(
            productsView,
            R.id.CV_ItemCart_Fideo_Quantity
        )

        val btnCheckout = view.findViewById<Button>(
            R.id.BTN_FRGCart_Checkout
        )

        btnCheckout.setOnClickListener {
            Toast.makeText(
                requireContext(),
                "GRACIAS POR SU COMPRA",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
    private fun configurarBotones(
        productsView: View,
        selectorId: Int
    ) {
        val selector = productsView.findViewById<View>(selectorId)
        val txtCantidad = selector.findViewById<TextView>(R.id.TXV_ItemCart_Quantity)
        val btnMas = selector.findViewById<TextView>(R.id.TXV_ItemCart_Increase)
        val btnMenos = selector.findViewById<TextView>(R.id.TXV_ItemCart_Decrease)

        if (txtCantidad.text.isNullOrBlank()) {
            txtCantidad.text = "0"
        }

        btnMas.setOnClickListener {
            val actual = txtCantidad.text.toString().toIntOrNull() ?: 0
            val nuevo = actual + 1
            txtCantidad.text = nuevo.toString()
            Toast.makeText(
                requireContext(),
                "MAS -> $nuevo",
                Toast.LENGTH_SHORT).show()
        }
        btnMenos.setOnClickListener {
            val actual = txtCantidad.text.toString().toIntOrNull() ?: 0
            if (actual > 0) {
                val nuevo = actual - 1
                txtCantidad.text = nuevo.toString()
                Toast.makeText(
                    requireContext(),
                    "MENOS -> $nuevo",
                    Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(requireContext(),
                    "No puede ser menor a 0",
                    Toast.LENGTH_SHORT).show()
            }
        }
    }
}