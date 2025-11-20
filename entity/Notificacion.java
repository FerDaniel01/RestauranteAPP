package com.example.restauranteapp.entity;


import jakarta.persistence.*;

@Entity
public class Notificacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String mensaje;
    private String tipo;

    @ManyToOne
    private Usuario destinatario;
}
