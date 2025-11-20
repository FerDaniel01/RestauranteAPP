package com.example.restauranteapp.controller;
// Importa el servicio que contiene la lógica de negocio relacionada con usuarios
import com.example.restauranteapp.service.UsuarioService;
// Importa anotaciones para construir controladores REST
import org.springframework.web.bind.annotation.*;
// Indica que esta clase es un controlador REST (responde a peticiones HTTP con datos JSON)
@RestController
@RequestMapping("/usuarios")// Define la ruta base para todas las peticiones que maneja este controlador: "/usuarios"
public class UsuarioController {
    // Declara una variable final para el servicio de usuarios (inyección de dependencias)
    private final UsuarioService usuarioService;
    // Constructor que recibe el servicio de usuarios e inicializa la variable
    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }
    // Define un endpoint POST en la ruta "/usuarios/login"
    @PostMapping("/login")
    // Metodo que recibe dos parámetros de la petición: correo y contraseña
    // Usa @RequestParam para extraerlos de los parámetros del cuerpo o URL
    public boolean login(@RequestParam String correo, @RequestParam String password) {
        // Llama al metodo iniciarSesion del servicio y devuelve true o false según el resultado
        return usuarioService.inciarSesion(correo, password);
    }
}
