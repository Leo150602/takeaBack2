package com.example.demo.repositorios;

import com.example.demo.modelos.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface IPedidoRepositorio extends JpaRepository<Pedido,Integer>{

    List<Pedido> findAllPedidos();
    Optional<Pedido> findById(Integer id);
}
