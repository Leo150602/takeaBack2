package com.example.demo.modelos;

import com.example.demo.ayudas.Departamentos;
import jakarta.persistence.*;

@Entity
@Table(name="cliente")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name="direccion",nullable = false, unique = false)
    private String direccion;

    @Column(name="calificacion",nullable = true, unique = false)
    private Double calificacion;

    @Column(name="refrencia_pago",nullable = false, unique = true)
    private String refrenciaPago;

    @Column(name="departamento",nullable = false, unique = false)
    private Departamentos departamento;

    @Column(name="ciudad",nullable = false, unique = false)
    private String ciudad;

    public Cliente() {
    }

    public Cliente( String direccion, Double calificacion, String refrenciaPago, Departamentos departamento, String ciudad) {

        this.direccion = direccion;
        this.calificacion = calificacion;
        this.refrenciaPago = refrenciaPago;
        this.departamento = departamento;
        this.ciudad = ciudad;
    }

    public Integer getId() {
        return id;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Double getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(Double calificacion) {
        this.calificacion = calificacion;
    }

    public String getRefrenciaPago() {
        return refrenciaPago;
    }

    public void setRefrenciaPago(String refrenciaPago) {
        this.refrenciaPago = refrenciaPago;
    }

    public Departamentos getDepartamento() {
        return departamento;
    }

    public void setDepartamento(Departamentos departamento) {
        departamento = departamento;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }
}
