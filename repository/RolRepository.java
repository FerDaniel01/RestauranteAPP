package com.example.restauranteapp.repository;

import com.example.restauranteapp.entity.Rol;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RolRepository extends JpaRepository<Rol,Integer> {
    Rol findByNombre(String nombre);
    Rol findRolById(int id);
}
