package com.trainibit.labs.spring_cajero_jpa_multisucursal.service;

import com.trainibit.labs.spring_cajero_jpa_multisucursal.dto.RecargaRequest;

import java.util.List;

public interface RecargaService {
    void recargarEfectivo(Long idSucursal, List<RecargaRequest> recargas);
}

