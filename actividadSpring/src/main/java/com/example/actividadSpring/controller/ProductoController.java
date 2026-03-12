package com.example.actividadSpring.controller;

import com.example.actividadSpring.model.Productos;
import com.example.actividadSpring.service.ProductoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    public List<Productos> obtenerProductos() {
        return productoService.obtenerProductos();
    }

    @GetMapping("/{id}")
    public Productos obtenerPorId(@PathVariable int id) {
        return productoService.obtenerPorId(id);
    }
}