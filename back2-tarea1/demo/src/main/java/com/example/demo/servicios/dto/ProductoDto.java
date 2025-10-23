package com.example.demo.servicios.dto;

public class ProductoDto {
    private Integer id;
    private String nombre;
    private String fotografia;
    private Integer precioUnitario;
    private String marca;
    private boolean aplicaDescuento;

    public ProductoDto() {
    }

    public ProductoDto(Integer id, String nombre, String fotografia, Integer precioUnitario, String marca, boolean aplicaDescuento) {
        this.id = id;
        this.nombre = nombre;
        this.fotografia = fotografia;
        this.precioUnitario = precioUnitario;
        this.marca = marca;
        this.aplicaDescuento = aplicaDescuento;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getFotografia() {
        return fotografia;
    }

    public void setFotografia(String fotografia) {
        this.fotografia = fotografia;
    }

    public Integer getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(Integer precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public boolean isAplicaDescuento() {
        return aplicaDescuento;
    }

    public void setAplicaDescuento(boolean aplicaDescuento) {
        this.aplicaDescuento = aplicaDescuento;
    }
}
