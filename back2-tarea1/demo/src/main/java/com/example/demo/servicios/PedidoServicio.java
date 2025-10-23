package com.example.demo.servicios;

import com.example.demo.modelos.Empleado;
import com.example.demo.modelos.Pedido;
import com.example.demo.repositorios.IPedidoRepositorio;
import com.example.demo.servicios.dto.PedidoDto;
import com.example.demo.servicios.mapas.IEmpleadoMapa;
import com.example.demo.servicios.mapas.IPedidoMapa;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class PedidoServicio {

    @Autowired
    public IPedidoRepositorio repo;

    @Autowired
    public IPedidoMapa mapa;

    public PedidoDto guardarPedido(Pedido pedido){
        Pedido pedidoGuardar =this.repo.save(pedido);
        if(pedido==null){
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Error al guardar el pedido en la base de datos"
            );
        }

        return mapa.convertir_pedido_a_dto(pedidoGuardar);
    }
}
