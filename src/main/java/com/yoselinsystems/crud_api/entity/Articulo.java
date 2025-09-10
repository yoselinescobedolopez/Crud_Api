package com.yoselinsystems.crud_api.entity;

import jakarta.persistence.*;

@Entity
@Table(name="articulos")

public class Articulo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombreherramienta;
    private Double precio;
    private String codigo;

    public Articulo() {
    }

    public Articulo(Long id, String nombreherramienta, Double precio, String codigo) {
        this.id = id;
        this.nombreherramienta = nombreherramienta;
        this.precio = precio;
        this.codigo = codigo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombreherramienta() {
        return nombreherramienta;
    }

    public void setNombreherramienta(String nombre) {
        this.nombreherramienta = nombre;
    }


    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

}
