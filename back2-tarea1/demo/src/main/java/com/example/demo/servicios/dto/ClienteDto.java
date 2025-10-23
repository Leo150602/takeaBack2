package com.example.demo.servicios.dto;

import com.example.demo.ayudas.Departamentos;

public class ClienteDto {
    private String direccion;
    private String refrenciaPago;
    private Departamentos departamento;
    private String ciudad;

    public ClienteDto() {
    }

    public ClienteDto(String direccion, String refrenciaPago, Departamentos departamento, String ciudad) {
        this.direccion = direccion;
        this.refrenciaPago = refrenciaPago;
        this.departamento = departamento;
        this.ciudad = ciudad;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getRefrenciaPago() {
        return refrenciaPago;
    }

    public Departamentos getDepartamento() {
        return departamento;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public void setRefrenciaPago(String refrenciaPago) {
        this.refrenciaPago = refrenciaPago;
    }

    public void setDepartamento(Departamentos departamento) {
        this.departamento = departamento;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }
}
