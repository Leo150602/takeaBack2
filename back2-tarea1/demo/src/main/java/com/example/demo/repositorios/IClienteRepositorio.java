package com.example.demo.repositorios;

import com.example.demo.modelos.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface IClienteRepositorio extends JpaRepository<Cliente,Integer> {
    List<Cliente> findByCiudad(String ciudad);
    List<Cliente> findAllClientes();
    Optional<Cliente> findByReferenciaPago(String referenciaPago);
}
