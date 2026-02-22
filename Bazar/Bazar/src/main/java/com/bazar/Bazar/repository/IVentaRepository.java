package com.bazar.Bazar.repository;

import com.bazar.Bazar.model.Venta;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;


import java.time.LocalDate;
import java.util.List;

public interface IVentaRepository extends JpaRepository<Venta,Long> {

    List<Venta> findByFecha(LocalDate fecha);


    @Query("""
       SELECT p.codigo, p.nombre, COUNT(v)
       FROM Venta v JOIN v.productos p
       GROUP BY p.codigo, p.nombre
       ORDER BY COUNT(v) DESC
       """)
    List<Object[]> rankingProductos(Pageable pageable);
}
