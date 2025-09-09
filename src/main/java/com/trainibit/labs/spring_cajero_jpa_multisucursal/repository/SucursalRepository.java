package com.trainibit.labs.spring_cajero_jpa_multisucursal.repository;

import com.trainibit.labs.spring_cajero_jpa_multisucursal.model.Sucursal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SucursalRepository extends JpaRepository<Sucursal, Long> {}

