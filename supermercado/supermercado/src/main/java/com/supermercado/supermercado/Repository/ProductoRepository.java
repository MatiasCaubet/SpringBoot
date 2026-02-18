package com.supermercado.supermercado.Repository;

import com.supermercado.supermercado.DTO.ProductoDTO;
import com.supermercado.supermercado.Model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProductoRepository extends JpaRepository <Producto, Long> {


    Optional<Producto> findByNombre(String nombre);



}
