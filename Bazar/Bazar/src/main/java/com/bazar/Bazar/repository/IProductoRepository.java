package com.bazar.Bazar.repository;

import com.bazar.Bazar.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IProductoRepository extends JpaRepository<Producto,Long> {

    List<Producto> findByCantidad(double cantidad);
}
