package com.supermercado.supermercado.Service;

import com.supermercado.supermercado.DTO.SucursalDTO;
import com.supermercado.supermercado.Model.Sucursal;

import java.util.List;

public interface ISucursalService {

    public List<SucursalDTO> listarSucursales();

    public SucursalDTO crearSucursal (SucursalDTO sucursalDTO);

    public SucursalDTO actualizarSucursal (Long id, SucursalDTO sucursalDTO);

    public void eliminarSucursal(Long id);


}
