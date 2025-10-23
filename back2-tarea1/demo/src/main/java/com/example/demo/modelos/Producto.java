package com.example.demo.modelos;

import com.example.demo.ayudas.Categoria;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name="products")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name="name",nullable = false, unique = true, length = 50)
    private String nombre;

    @Column(name="photos",nullable = false, unique = true, length = 50)
    private String fotografia;

    @Column(name="description",nullable = false, unique = true, length = 100)
    private String descripcion;

    @Enumerated(EnumType.STRING)
    @Column(name="category",nullable = false, unique = false)
    private Categoria categoria;

    @Column(name="price",nullable = false, unique = false)
    private Integer precioUnitario;

    @Column(name="brand",nullable = false, unique = false, length = 20)
    private String marca;

    @Column(name="isDiscount",nullable = true)
    private boolean aplicaDescuento;


    @ManyToOne
    @JoinColumn(name = "fk_pedido", referencedColumnName = "id")
    @JsonBackReference(value = "relacionpedidoproducto")
    private Pedido pedido;

    public Producto() {
    }

    public Producto(Integer id, String nombre, String fotografia, String descripcion, Categoria categoria, Integer precioUnitario, String marca, boolean aplicaDescuento) {
        this.id = id;
        this.nombre = nombre;
        this.fotografia = fotografia;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.precioUnitario = precioUnitario;
        this.marca = marca;
        this.aplicaDescuento = aplicaDescuento;
    }
}
