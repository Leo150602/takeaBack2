package com.example.demo.servicios.mapas;

import com.example.demo.modelos.Producto;
import com.example.demo.servicios.dto.ProductoDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IProductoMapa {


    @Mapping(source = "id", target = "id")
    @Mapping(source = "nombre", target = "nombre")
    @Mapping(source = "fotografia", target = "fotografia")
    @Mapping(source = "precioUnitario", target = "precioUnitario")
    @Mapping(source = "marca", target = "marca")
    @Mapping(source = "aplicaDescuento", target = "aplicaDescuento")
    ProductoDto convertir_producto_a_dto(Producto producto);

    List<ProductoDto> convertir_lista_a_lista_dto(List<Producto> lista);


}
