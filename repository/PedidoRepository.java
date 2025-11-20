package com.example.restauranteapp.repository;

import com.example.restauranteapp.entity.Cliente;
import com.example.restauranteapp.entity.Pedido;
import com.example.restauranteapp.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface PedidoRepository extends JpaRepository<Pedido,Integer> {
    Pedido findByMesa(int mesa);
    Pedido findByCliente(Cliente cliente);

   // Pedido findByStatus(String estado);
    List<Pedido> findByEstado(String estado);
    List<Pedido> findByFechaBetween(LocalDate fecha1, LocalDate fecha2);
    List<Pedido> findByFechaGreaterThan(LocalDate fechaCaducidad);
    List<Pedido> findByFechaLessThan(LocalDate fechaCaducidad);
   // List<Pedido> findByProductoContains(Producto productos);

}


/*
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
*/
