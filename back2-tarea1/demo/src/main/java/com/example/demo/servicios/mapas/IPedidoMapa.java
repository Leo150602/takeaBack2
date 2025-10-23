package com.example.demo.servicios.mapas;

import com.example.demo.modelos.Pedido;
import com.example.demo.servicios.dto.PedidoDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IPedidoMapa {

    @Mapping(source = "id", target = "id")
    @Mapping(source = "fechaCreacion", target = "fechaCreacion")
    @Mapping(source = "fechaEntrega", target = "fechaEntrega")
    PedidoDto convertir_pedido_a_dto(Pedido pedido);

    List<PedidoDto> convertir_lista_a_lista_dto(List<Pedido> lista);

}
