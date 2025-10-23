package com.example.demo.servicios.mapas;

import com.example.demo.modelos.Cliente;
import com.example.demo.servicios.dto.ClienteDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IClienteMapa {

    @Mapping(source = "direccion", target = "direccion")
    @Mapping(source = "refrenciaPago", target = "refrenciaPago")
    @Mapping(source = "departamento", target = "departamento")
    @Mapping(source = "ciudad", target = "ciudad")
    ClienteDto convertir_cliente_a_dto(Cliente cliente);

    List<ClienteDto> convertir_lista_a_lista_dto(List<Cliente> lista);




}
