package com.example.restauranteapp.repository;
// Importa la clase Usuario, que es la entidad que se va a gestionar en la base de datos
import com.example.restauranteapp.entity.Usuario;
// Importa JpaRepository, que proporciona métodos CRUD y de consulta para trabajar con entidades JPA
import org.springframework.data.jpa.repository.JpaRepository;
// Define una interfaz que extiende JpaRepository para la entidad Usuario con clave primaria de tipo Integer
public interface UsuarioRepository extends JpaRepository<Usuario,Integer> {
    /*Metodo para buscar un usuario por su nombre*/
    Usuario findByNombre(String nombre);
    // Metodo para buscar un usuario por su email
    Usuario findByEmail(String email);
    // Metodo para buscar un usuario por su ID
    Usuario findUserById(int id);
}
