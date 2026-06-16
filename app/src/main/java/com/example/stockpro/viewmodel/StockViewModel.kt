package com.example.stockpro.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.stockpro.model.Producto

class StockViewModel : ViewModel() {

    val productos = mutableStateListOf(
        Producto(1, "Cemento 50kg",   "Saco de cemento gris Portland",      8.50,  12),
        Producto(2, "diluyente",      "litro de diluyente",                 3.20,   5),
        Producto(3, "Pintura Blanca", "Galón pintura látex interior",       15.00,  0),
        Producto(4, "Tubo PVC 1/2\"", "Tubo PVC de media pulgada 3m",       2.80,  20),
        Producto(5, "Clavos 2\"",     "Caja de clavos de 2 pulgadas 1kg",   3.10,   4),
        Producto(6, "Silicón Blanco", "Cartucho silicón sellador blanco",   5.60,   7)
    )


    fun obtenerProducto(id: Int): Producto? {
        return productos.find { it.id == id }
    }


    fun actualizarStock(id: Int, nuevaCantidad: Int) {
        val index = productos.indexOfFirst { it.id == id }
        if (index != -1) {
            productos[index] = productos[index].copy(stockActual = nuevaCantidad)
        }
    }


    fun calcularValorTotalInventario(): Double {
        return productos.sumOf { it.precio * it.stockActual }
    }


    fun obtenerProductosEnRiesgo(): List<Producto> {
        return productos.filter { it.stockActual < 5 }
    }

    fun contarProductosSinStock(): Int {
        return productos.count { it.stockActual == 0 }
    }
}