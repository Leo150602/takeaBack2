package com.example.demo.servicios.dto;

import com.example.demo.modelos.Empleado;

public class UsuarioDto {

    private String nombres;
    private String correo;
    private String contraseña;
    private Empleado empleado;

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }

    public UsuarioDto(String nombres, String correo, String contraseña, Empleado empleado) {
        this.nombres = nombres;
        this.correo = correo;
        this.contraseña = contraseña;
        this.empleado = empleado;
    }

    public UsuarioDto() {
    }
}
