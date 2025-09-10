package com.yoselinsystems.crud_api.entity;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name="ventas")
public class Venta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Double total;
    private Date fechaVenta;

    @ManyToOne
    @JoinColumn(name = "persons_id")
    private Person person;

    @ManyToOne
    @JoinColumn(name = "empleados_id")
    private Empleado empleado;

    public Venta() {
    }
    public Venta(Long id, Person person, Empleado empleado, Double total, Date fechaVenta) {
        this.id = id;
        this.person = person;
        this.empleado = empleado;
        this.total = total;
        this.fechaVenta = fechaVenta;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Person getPerson() {
        return person;
    }

    public void setPerson(Person person) {
        this.person = person;
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }


    public Double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public Date getFechaVenta() {
        return fechaVenta;
    }

    public void setFechaVenta(Date fechaVenta) {
        this.fechaVenta = fechaVenta;
    }

}






