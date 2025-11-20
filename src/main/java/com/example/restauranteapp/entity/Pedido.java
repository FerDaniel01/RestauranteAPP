package com.example.restauranteapp.entity;


import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToMany
    private List<Producto> productos;
    private String estado;
    private String tipoEntrega;
    private int mesa;
    private String tiempoEstimado;
    private LocalDateTime fecha;

    @ManyToOne
    private Cliente cliente;

}
