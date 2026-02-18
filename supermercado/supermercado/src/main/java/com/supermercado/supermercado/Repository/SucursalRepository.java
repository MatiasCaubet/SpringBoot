package com.supermercado.supermercado.Repository;

import com.supermercado.supermercado.DTO.SucursalDTO;
import com.supermercado.supermercado.Model.Sucursal;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SucursalRepository extends JpaRepository <Sucursal, Long> {
}
