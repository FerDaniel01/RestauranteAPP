package com.example.restauranteapp.service;

import com.example.restauranteapp.entity.Kiosco;

import com.example.restauranteapp.repository.KioscoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class KioscoService {
    private final KioscoRepository kioscoRepository;
    public KioscoService(KioscoRepository kioscoRepository) {
        this.kioscoRepository = kioscoRepository;

    }

    public List<Kiosco> listarKioscos(){
        return kioscoRepository.findAll();
    }

    public Kiosco registrarKiosko(Kiosco kiosko){
        return kioscoRepository.save(kiosko);
    }

    public Kiosco actualizarEstado(int id, String nuevoEstado){
        Kiosco kiosko = kioscoRepository.findById(id).orElseThrow(() -> new RuntimeException("Kiosko no encontrado"));
        kiosko.setEstado(nuevoEstado);
        return kioscoRepository.save(kiosko);

    }
}
