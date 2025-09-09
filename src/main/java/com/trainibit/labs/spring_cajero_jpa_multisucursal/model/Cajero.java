package com.trainibit.labs.spring_cajero_jpa_multisucursal.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "cajeros")
public class Cajero {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cajero")
    private Long id;

    private String numero;

    @ManyToOne
    @JoinColumn(name = "id_sucursal")
    private Sucursal sucursal;

    @OneToMany(mappedBy = "cajero", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Efectivo> efectivo = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Sucursal getSucursal() {
        return sucursal;
    }

    public void setSucursal(Sucursal sucursal) {
        this.sucursal = sucursal;
    }

    public List<Efectivo> getEfectivo() {
        return efectivo;
    }

    public void setEfectivo(List<Efectivo> efectivo) {
        this.efectivo = efectivo;
    }
}


