package com.example.demo.repositorios;

import com.example.demo.modelos.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface IEmpleadoRepositorio extends JpaRepository<Empleado,Integer> {

    List<Empleado> findByCargo(String cargo);
    Optional<Empleado> findById(Integer id);
}
