package com.supermercado.supermercado.Mapper;

import com.supermercado.supermercado.DTO.DetalleVentaDTO;
import com.supermercado.supermercado.DTO.ProductoDTO;
import com.supermercado.supermercado.DTO.SucursalDTO;
import com.supermercado.supermercado.DTO.VentaDTO;
import com.supermercado.supermercado.Model.DetalleVenta;
import com.supermercado.supermercado.Model.Producto;
import com.supermercado.supermercado.Model.Sucursal;
import com.supermercado.supermercado.Model.Venta;

import java.util.stream.Collectors;

public class Mapper {

    //mapeo de las clases del modelo a sus DTOs correspondientes

    public static ProductoDTO toDTO(Producto p) {
        if (p == null) {
            return null;
        }
        return ProductoDTO.builder()
                .id (p.getId())
                .nombre (p.getNombre())
                .categoria (p.getCategoria())
                .precio (p.getPrecio())
                .cantidad (p.getCantidad())
                .build();
    }

    public static VentaDTO toDTO(Venta v) {
        if (v == null) {
            return null;
        }
        var detalle = v.getDetalle().stream()
                           .map(d -> DetalleVentaDTO.builder()
                                   .id(d.getId())
                                   .nombre(d.getProducto().getNombre())
                                   .cantidad(d.getCantidad())
                                   .precio (d.getPrecio())
                                   .subtotal(d.getPrecio()*d.getCantidad())
                                   .build()).toList();

        var total = detalle.stream().map(DetalleVentaDTO::getSubtotal).reduce(0.0, Double::sum);

        return VentaDTO.builder()
                .id(v.getId())
                .fecha(v.getFecha())
                .estado(v.getEstado())
                .sucursalId(v.getSucursal().getID())
                .detalleVentas(detalle)
                .total(total)
                .build();

    }

    public static SucursalDTO toDTO(Sucursal s) {
        if (s == null) {
            return null;
        }
        return SucursalDTO.builder()
                .ID(s.getID())
                .nombre(s.getNombre())
                .direccion(s.getDireccion())
                .build();

    }




}
