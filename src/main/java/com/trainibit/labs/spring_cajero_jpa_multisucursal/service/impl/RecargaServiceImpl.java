package com.trainibit.labs.spring_cajero_jpa_multisucursal.service.impl;

import com.trainibit.labs.spring_cajero_jpa_multisucursal.dto.DenominacionDTO;
import com.trainibit.labs.spring_cajero_jpa_multisucursal.dto.RecargaRequest;
import com.trainibit.labs.spring_cajero_jpa_multisucursal.model.Cajero;
import com.trainibit.labs.spring_cajero_jpa_multisucursal.model.Efectivo;
import com.trainibit.labs.spring_cajero_jpa_multisucursal.model.Sucursal;
import com.trainibit.labs.spring_cajero_jpa_multisucursal.repository.CajeroRepository;
import com.trainibit.labs.spring_cajero_jpa_multisucursal.repository.SucursalRepository;
import com.trainibit.labs.spring_cajero_jpa_multisucursal.service.RecargaService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecargaServiceImpl implements RecargaService {

    @Autowired
    private SucursalRepository sucursalRepository;

    @Autowired
    private CajeroRepository cajeroRepository;

    @Override
    @Transactional
    public void recargarEfectivo(Long idSucursal, List<RecargaRequest> recargas) {
        Sucursal sucursal = sucursalRepository.findById(idSucursal)
                .orElseThrow(() -> new RuntimeException("Sucursal no encontrada"));

        for (RecargaRequest request : recargas) {
            Cajero cajero = cajeroRepository.findByIdAndSucursalId(request.getId_cajero(), idSucursal)
                    .orElseThrow(() -> new RuntimeException("Cajero no encontrado en esta sucursal"));

            // Limpiar efectivo anterior
            cajero.getEfectivo().clear();

            // Agregar nuevo efectivo
            for (DenominacionDTO dto : request.getEfectivo()) {
                Efectivo e = new Efectivo();
                e.setDenominacion(dto.getDenominacion());
                e.setCantidad(dto.getCantidad());
                e.setTipo(dto.getTipo());
                e.setCajero(cajero);
                cajero.getEfectivo().add(e);
            }

            cajeroRepository.save(cajero);
        }
    }
}

