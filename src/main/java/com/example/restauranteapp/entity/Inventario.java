package com.example.restauranteapp.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class Inventario {// se define la clase inventario como entidad para ser interpretada como una tabla
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;// este es el identificador de la tabla inventario
    private String insumo;
    private float cantidad;
    private LocalDate fechaCaducidad;

}
