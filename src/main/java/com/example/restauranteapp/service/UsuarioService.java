package com.example.restauranteapp.service;

// Importa la clase Usuario, que representa la entidad de usuario en la base de datos
import com.example.restauranteapp.entity.Usuario;

// Importa el repositorio que permite acceder a los datos de usuarios en la base de datos
import com.example.restauranteapp.repository.UsuarioRepository;
// Indica que esta clase es un servicio gestionado por Spring (parte de la capa de lógica de negocio)
import org.springframework.stereotype.Service;
// Anotación que marca esta clase como un servicio de Spring, para que pueda ser inyectado en otros componentes
@Service
public class UsuarioService {
    // Declara una variable final para el repositorio de usuarios, que será inyectado por Spring
    private final UsuarioRepository usuarioRepository;
    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }
    // Metodo público que verifica si un usuario puede iniciar sesión con el correo y la contraseña proporcionados
    public boolean inciarSesion(String email, String password) {
        // Busca en la base de datos un usuario que tenga el correo proporcionado
        Usuario usuario = usuarioRepository.findByEmail(email);
        // Devuelve true si el usuario existe y la contraseña coincide; false en caso contrario
        return usuario != null && usuario.getPassword().equals(password);
    }

}
