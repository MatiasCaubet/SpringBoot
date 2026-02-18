package com.supermercado.supermercado.Service;


import com.supermercado.supermercado.DTO.SucursalDTO;
import com.supermercado.supermercado.Mapper.Mapper;
import com.supermercado.supermercado.Model.Sucursal;
import com.supermercado.supermercado.Repository.SucursalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SucursalService implements ISucursalService {
    @Autowired
    private SucursalRepository repositorio;


    public List<SucursalDTO> listarSucursales(){
        return repositorio.findAll().stream().map(Mapper::toDTO).toList();
    }

    @Override
    public SucursalDTO crearSucursal(SucursalDTO sucursalDTO) {
      Sucursal sucursal = Sucursal.builder()
              .ID(sucursalDTO.getID())
              .nombre(sucursalDTO.getNombre())
              .direccion(sucursalDTO.getDireccion())
              .build();
      return Mapper.toDTO(repositorio.save(sucursal));

    }

    @Override
    public SucursalDTO actualizarSucursal(Long id, SucursalDTO sucursalDTO) {
        Sucursal sucursal = repositorio.findById(id).orElseThrow(() -> new RuntimeException("Sucursal no encontrado"));

        sucursal.setNombre(sucursalDTO.getNombre());
        sucursal.setDireccion(sucursalDTO.getDireccion());

        return Mapper.toDTO(repositorio.save(sucursal));
    }

    @Override
    public void eliminarSucursal(Long id) {

        if (!repositorio.existsById(id)) {
            throw new RuntimeException("Sucursal no encontrado");
        }
        repositorio.deleteById(id);

    }

}
