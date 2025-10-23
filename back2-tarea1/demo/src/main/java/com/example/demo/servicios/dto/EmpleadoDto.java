package com.example.demo.servicios.dto;

import com.example.demo.ayudas.Cargos;
import com.example.demo.ayudas.Sedes;

public class EmpleadoDto {

    private Cargos cargo;
    private Integer salario;
    private Sedes sede;

    public EmpleadoDto() {
    }

    public EmpleadoDto(Cargos cargo, Integer salario, Sedes sede) {
        this.cargo = cargo;
        this.salario = salario;
        this.sede = sede;
    }

    public Cargos getCargo() {
        return cargo;
    }

    public Integer getSalario() {
        return salario;
    }

    public Sedes getSede() {
        return sede;
    }

    public void setCargo(Cargos cargo) {
        this.cargo = cargo;
    }

    public void setSalario(Integer salario) {
        this.salario = salario;
    }

    public void setSede(Sedes sede) {
        this.sede = sede;
    }
}
