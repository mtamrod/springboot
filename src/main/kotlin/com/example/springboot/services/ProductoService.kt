package com.example.springboot.services

import com.example.springboot.models.Producto
import org.springframework.stereotype.Service

@Service
class ProductoService {

    private val productos = mutableListOf(
        Producto(1, "Teclado", 19.99),
        Producto(2, "Ratón", 9.99),
        Producto(3, "Monitor", 129.99)
    )

    fun listar(): List<Producto> = productos

    fun obtener(id: Long): Producto? = productos.find { it.id == id }

    fun crear(producto: Producto): Producto {
        productos.add(producto)
        return producto
    }

    fun actualizar(id: Long, producto: Producto): Producto? {
        val index = productos.indexOfFirst { it.id == id }
        return if (index != -1) {
            productos[index] = producto
            producto
        } else null
    }

    fun eliminar(id: Long) {
        productos.removeIf { it.id == id }
    }
}
