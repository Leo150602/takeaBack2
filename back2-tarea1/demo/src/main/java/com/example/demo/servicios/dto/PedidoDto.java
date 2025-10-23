package com.example.demo.servicios.dto;

import java.time.LocalDate;

public class PedidoDto {
    private Integer id;
    private LocalDate fechaCreacion;
    private LocalDate fechaEntrega;

    public PedidoDto() {
    }

    public PedidoDto(Integer id, LocalDate fechaCreacion, LocalDate fechaEntrega) {
        this.id = id;
        this.fechaCreacion = fechaCreacion;
        this.fechaEntrega = fechaEntrega;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDate getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDate fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public LocalDate getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(LocalDate fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }
}
