package com.trainibit.labs.spring_cajero_jpa_multisucursal.dto;

import java.util.List;

public class RecargaRequest {

    private Long id_cajero;
    private List<DenominacionDTO> efectivo;

    public Long getId_cajero() {
        return id_cajero;
    }

    public void setId_cajero(Long id_cajero) {
        this.id_cajero = id_cajero;
    }

    public List<DenominacionDTO> getEfectivo() {
        return efectivo;
    }

    public void setEfectivo(List<DenominacionDTO> efectivo) {
        this.efectivo = efectivo;
    }
}

