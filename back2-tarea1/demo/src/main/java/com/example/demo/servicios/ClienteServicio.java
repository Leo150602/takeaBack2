package com.example.demo.servicios;

import com.example.demo.modelos.Cliente;
import com.example.demo.repositorios.IClienteRepositorio;
import com.example.demo.servicios.dto.ClienteDto;
import com.example.demo.servicios.mapas.IClienteMapa;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ClienteServicio {

    @Autowired
    public IClienteRepositorio repo;

    @Autowired
    public IClienteMapa mapa;

    public ClienteDto guardaCliente(Cliente datosCliente){

        if (datosCliente.getCiudad()==null || datosCliente.getDepartamento()==null || datosCliente.getDireccion()==null || datosCliente.getRefrenciaPago()==null){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Los campos no pueden ser nulos"
            );
        }

        if (datosCliente.getDireccion().length() > 50){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La direccion debe tener al menos 50 caracteres"
            );

        }
        Cliente cliente = repo.save(datosCliente);
        if(cliente==null){
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Error al guardar el usuario en la base de datos"
            );
        }

        return mapa.convertir_cliente_a_dto(cliente);
    }

}
