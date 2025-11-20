package com.example.restauranteapp.repository;

import com.example.restauranteapp.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {
    Producto findByNombre(String nombre);
    List<Producto> findByNombreContaining(String nombre);
    Producto findById(int id);
    Producto findByCodigo(String codigo);
    List<Producto> findByCategoria(String categoria);
    List<Producto> findByPrecio(float precio);
    List<Producto> findByPrecioBetween(float precio1, float precio2);
    List<Producto> findByPrecioGreaterThan(float precio);
    List<Producto> findByPrecioLessThan(float precio);
    List<Producto> findByFechaCaducidad(LocalDate fechaCaducidad);
    List<Producto> findByFechaLessThan(LocalDate fechaCaducidad);
    List<Producto> findByFechaGreaterThan(LocalDate fechaCaducidad);
    List<Producto> findByFechaBetween(LocalDate fecha1, LocalDate fecha2);
    /*
     private int id;
    private String nombre;
    private String descripcion;
    private float precio;
    private boolean disponible;
    private String categoria;
    private LocalDate fechaCaducidad;
    private String tipoMedida;
     */
}
