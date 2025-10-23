package com.example.demo.servicios;

import com.example.demo.modelos.Pedido;
import com.example.demo.modelos.Producto;
import com.example.demo.repositorios.IProductoRepositorio;
import com.example.demo.servicios.dto.ProductoDto;
import com.example.demo.servicios.mapas.IProductoMapa;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ProducoServicio {
    @Autowired
    public IProductoRepositorio repo;

    @Autowired
    public IProductoMapa mapa;

    public ProductoDto guardarProducto(Producto producto){

        Producto productoGuardar =this.repo.save(producto);
        if(producto==null){
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Error al guardar el producto en la base de datos"
            );
        }

        return mapa.convertir_producto_a_dto(productoGuardar);
    }
}
