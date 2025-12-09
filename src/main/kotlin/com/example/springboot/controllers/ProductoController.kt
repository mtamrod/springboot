package com.example.springboot.controllers

import com.example.springboot.models.Producto
import com.example.springboot.services.ProductoService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/productos")
@CrossOrigin("*") // IMPORTANTE para permitir acceso desde tu app Android
class ProductoController(
    private val service: ProductoService
) {

    @GetMapping
    fun listar(): List<Producto> = service.listar()

    @GetMapping("/{id}")
    fun obtener(@PathVariable id: Long) = service.obtener(id)

    @PostMapping
    fun crear(@RequestBody producto: Producto) = service.crear(producto)

    @PutMapping("/{id}")
    fun actualizar(@PathVariable id: Long, @RequestBody producto: Producto) =
        service.actualizar(id, producto)

    @DeleteMapping("/{id}")
    fun eliminar(@PathVariable id: Long) = service.eliminar(id)
}
