package com.example.demo.servicios.mapas;

import com.example.demo.modelos.Producto;
import com.example.demo.modelos.Usuario;
import com.example.demo.servicios.dto.ProductoDto;
import com.example.demo.servicios.dto.UsuarioDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IUsuarioMapa {

    @Mapping(source = "nombres", target = "nombres")
    @Mapping(source = "correo", target = "correo")
    @Mapping(source = "contraseña", target = "contraseña")
    @Mapping(source = "empleado", target = "empleado")
    UsuarioDto convertir_usuario_a_dto(Usuario usuario);

    List<UsuarioDto> convertir_lista_a_lista_dto(List<Usuario> lista);

}
