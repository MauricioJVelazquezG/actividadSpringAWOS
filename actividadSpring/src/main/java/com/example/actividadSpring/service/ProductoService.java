package com.example.actividadSpring.service;

import com.example.actividadSpring.model.Productos;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductoService {

    private List<Productos> producto = new ArrayList<>();

    public ProductoService() {
        producto.add(new Productos(1, "Pastel"));
        producto.add(new Productos(2, "Globos"));
        producto.add(new Productos(3, "Velas"));
        producto.add(new Productos(4, "Gorros de Fiesta"));
    }

    public List<Productos> obtenerProductos() {
        return producto;
    }

    public Productos obtenerPorId(int id) {

        for (Productos p : producto) {
            if (p.getId() == id) {
                return p;
            }
        }

        return null;
    }
}