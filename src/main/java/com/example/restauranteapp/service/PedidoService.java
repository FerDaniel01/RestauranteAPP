package com.example.restauranteapp.service;

import com.example.restauranteapp.entity.Pedido;
import com.example.restauranteapp.repository.PedidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService {
    private final PedidoRepository pedidoRepository;
    public PedidoService(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    public List<Pedido> ListarPedidos(){
        return pedidoRepository.findAll();

    }


    public Pedido guardarPedido(Pedido pedido) {
        return pedidoRepository.save(pedido);
    }
}
