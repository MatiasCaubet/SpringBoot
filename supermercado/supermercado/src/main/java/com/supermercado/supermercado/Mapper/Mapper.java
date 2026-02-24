package com.supermercado.supermercado.Mapper;

import com.supermercado.supermercado.DTO.DetalleVentaDTO;
import com.supermercado.supermercado.DTO.ProductoDTO;
import com.supermercado.supermercado.DTO.SucursalDTO;
import com.supermercado.supermercado.DTO.VentaDTO;
import com.supermercado.supermercado.Model.Producto;
import com.supermercado.supermercado.Model.Sucursal;
import com.supermercado.supermercado.Model.Venta;

public class Mapper {

    //mapeo de las clases del modelo a sus DTOs correspondientes

    public static ProductoDTO toDTO(Producto producto) {
        if (producto == null) {
            return null;
        }
        return ProductoDTO.builder()
                .id (producto.getId())
                .nombre (producto.getNombre())
                .categoria (producto.getCategoria())
                .precio (producto.getPrecio())
                .cantidad (producto.getCantidad())
                .build();
    }

    public static VentaDTO toDTO(Venta venta) {
        if (venta == null) {
            return null;
        }
        var detalle = venta.getDetalle().stream()
                           .map(d -> DetalleVentaDTO.builder()
                                   .id(d.getId())
                                   .nombre(d.getProducto().getNombre())
                                   .cantidad(d.getCantidad())
                                   .precio (d.getPrecio())
                                   .subtotal(d.getPrecio()*d.getCantidad())
                                   .build()).toList();

        var total = detalle.stream().map(DetalleVentaDTO::getSubtotal).reduce(0.0, Double::sum);

        return VentaDTO.builder()
                .id(venta.getId())
                .fecha(venta.getFecha())
                .estado(venta.getEstado())
                .sucursalId(venta.getSucursal().getID())
                .detalleVentas(detalle)
                .total(total)
                .build();

    }

    public static SucursalDTO toDTO(Sucursal sucursal) {
        if (sucursal == null) {
            return null;
        }
        return SucursalDTO.builder()
                .id(sucursal.getID())
                .nombre(sucursal.getNombre())
                .direccion(sucursal.getDireccion())
                .build();

    }




}
