package com.supermercado.supermercado.Repository;

import com.supermercado.supermercado.DTO.ProductoDTO;
import com.supermercado.supermercado.Model.Producto;
import com.supermercado.supermercado.Model.Venta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import org.springframework.data.domain.Pageable;
import java.util.List;

public interface VentaRepository extends JpaRepository<Venta, Long> {

    @Query("""
    select d.producto
    from Venta v join v.detalle d
    group by d.producto
    order by sum(d.cantidad) desc
  """)
    List<Producto> productoMasVendido(Pageable pageable);
}
