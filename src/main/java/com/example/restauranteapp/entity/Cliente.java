package com.example.restauranteapp.entity;

import jakarta.persistence.Entity;

@Entity
public class Cliente extends Usuario {
    private String direccion;
    private String telefono;
}
