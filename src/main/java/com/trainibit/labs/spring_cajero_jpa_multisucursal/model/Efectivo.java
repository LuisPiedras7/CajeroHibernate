package com.trainibit.labs.spring_cajero_jpa_multisucursal.model;

import jakarta.persistence.*;

@Entity
@Table(name = "efectivo")
public class Efectivo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_efectivo")
    private Long id;

    private int denominacion;

    private int cantidad;

    private String tipo;

    @ManyToOne
    @JoinColumn(name = "id_cajero")
    private Cajero cajero;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getDenominacion() {
        return denominacion;
    }

    public void setDenominacion(int denominacion) {
        this.denominacion = denominacion;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Cajero getCajero() {
        return cajero;
    }

    public void setCajero(Cajero cajero) {
        this.cajero = cajero;
    }
}
