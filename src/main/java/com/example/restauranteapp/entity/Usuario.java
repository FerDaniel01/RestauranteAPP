package com.example.restauranteapp.entity;

import jakarta.persistence.*;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // decorador que permite crear cada id de forma automatica incremental
    private Long id;
    // se definen los campor para almacenar la informacion de la tabla
    private String nombre;
    private String apellido;
    private String email;
    private String password;

    @ManyToOne
    private Rol rol;

// construtor vacio requerido por JPA para instanciar objetos
    public Usuario() {
    }
    //constructor que permite crear usuario con los siguientes parametros
    public Usuario(String nombre, String apellido, String email, String password) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.password = password;

    }
//metodos para obtener la informacion de los cada campo
    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public Rol getRol() {
        return rol;
    }

    public String getApellido() {
        return apellido;
    }

    public String getNombre() {
        return nombre;
    }

    public Long getId() {
        return id;
    }
    //metodos para establecer la inforcion de cada campo
    public void setId(Long id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }
}
