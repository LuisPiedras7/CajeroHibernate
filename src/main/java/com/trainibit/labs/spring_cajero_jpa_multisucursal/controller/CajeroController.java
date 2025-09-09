package com.trainibit.labs.spring_cajero_jpa_multisucursal.controller;

import com.trainibit.labs.spring_cajero_jpa_multisucursal.dto.RecargaRequest;
import com.trainibit.labs.spring_cajero_jpa_multisucursal.service.RecargaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/sucursales")
public class CajeroController {

    @Autowired
    private RecargaService recargaService;

    @PostMapping("/{idSucursal}/cajeros")
    public ResponseEntity<?> recargar(
            @PathVariable Long idSucursal,
            @RequestBody List<RecargaRequest> recargaRequests) {

        recargaService.recargarEfectivo(idSucursal, recargaRequests);
        return ResponseEntity.ok("Recarga realizada con éxito");
    }
}

