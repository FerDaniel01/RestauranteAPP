package com.example.restauranteapp.entity;

import jakarta.persistence.*;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;

@Entity
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nombre;
    private String descripcion;
    private float precio;
    private boolean disponible;
    private String categoria;
    private LocalDate fechaCaducidad;
    private String tipoMedida;
    private String codigo;
    private LocalDate fecha;

}
