package com.example.demo.servicios;

import com.example.demo.modelos.Empleado;
import com.example.demo.repositorios.IEmpleadoRepositorio;
import com.example.demo.servicios.dto.EmpleadoDto;
import com.example.demo.servicios.mapas.IEmpleadoMapa;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class EmpleadoServicio {

    @Autowired
    public IEmpleadoRepositorio repo;

    @Autowired
    public IEmpleadoMapa mapa;

    public EmpleadoDto guardarEmpleado(Empleado empleado){
        if(empleado.getSalario()<1400000){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "el salario no debe ser menor al salario minimo"
            );
        }

        Empleado empleadoGuardar =this.repo.save(empleado);
        if(empleado==null){
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Error al guardar el empleado en la base de datos"
            );
        }

        return mapa.convertir_empleado_a_dto(empleadoGuardar);
    }
}
