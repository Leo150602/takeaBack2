package com.example.demo.servicios.mapas;

import com.example.demo.modelos.Empleado;
import com.example.demo.servicios.dto.EmpleadoDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
@Mapper(componentModel = "spring")
public interface IEmpleadoMapa {


    @Mapping(source = "cargo", target = "cargo")
    @Mapping(source = "salario", target = "salario")
    @Mapping(source = "sede", target = "sede")
    EmpleadoDto convertir_empleado_a_dto(Empleado empleado);

    List<EmpleadoDto> convertir_lista_a_lista_dto(List<Empleado> lista);



}
