package com.example.restauranteapp.controller;

import com.example.restauranteapp.entity.Kiosco;
import com.example.restauranteapp.service.KioscoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/kioscos")
public class KioscoController {

    private final KioscoService kioscoService;

    public KioscoController(KioscoService kioscoService) {
        this.kioscoService = kioscoService;
    }

    @GetMapping
    public List<Kiosco> listar() {
        return kioscoService.listarKioscos();
    }

    @PostMapping
    public Kiosco registrar(@RequestBody Kiosco kiosco) {
        return kioscoService.registrarKiosko(kiosco);
    }

    @PutMapping("/{id}/estado")
    public Kiosco actualizarEstado(@PathVariable Integer id, @RequestParam String estado) {
        return kioscoService.actualizarEstado(id, estado);
    }

}
