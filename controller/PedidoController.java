package com.example.restauranteapp.controller;

import com.example.restauranteapp.entity.Pedido;
import com.example.restauranteapp.service.PedidoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {
    private final PedidoService pedidoService;
    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }
    @GetMapping
    public List<Pedido> Listar(){
        return pedidoService.ListarPedidos();

    }

    @PostMapping
    public Pedido crear(@RequestBody Pedido pedido) {
        return pedidoService.guardarPedido(pedido);
    }
}
