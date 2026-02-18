package com.supermercado.supermercado.Service;

import com.supermercado.supermercado.DTO.VentaDTO;

import java.util.List;

public interface IVentaService {


    public List<VentaDTO> listarVentas();

    public VentaDTO crearVenta(VentaDTO venta);

    public VentaDTO actualizarVenta( Long id, VentaDTO venta);

    public void eliminarVenta(Long id);
}
