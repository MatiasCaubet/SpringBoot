package com.bazar.Bazar.service;

import com.bazar.Bazar.model.Producto;
import com.bazar.Bazar.model.Venta;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface IVentaService {

    public Venta crearVenta(Venta venta);

    public List<Venta> listarVentas();

    public Venta buscarVentaPorId(Long codigo_venta);

    public void eliminarVentaPorId(Long codigo_venta);

    public Venta editarVentaPorId(Long codigo_venta, Venta venta);

    public List<Producto> devolverProductosDeVenta(Long idProducto);

    public Map<String, Object> resumenVentasPorDia(LocalDate fecha);

    public Map<String, Object> mayorVenta();

}
