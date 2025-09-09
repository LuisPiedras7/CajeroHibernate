package com.trainibit.labs.spring_cajero_jpa_multisucursal.repository;

import com.trainibit.labs.spring_cajero_jpa_multisucursal.model.Cajero;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CajeroRepository extends JpaRepository<Cajero, Long> {
    Optional<Cajero> findByIdAndSucursalId(Long idCajero, Long idSucursal);
}

