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
              .ID(sucursalDTO.getId())
              .nombre(sucursalDTO.getNombre())
              .direccion(sucursalDTO.getDireccion())
              .build();
      return Mapper.toDTO(repositorio.save(sucursal));

    }

    private Sucursal buscarSucursalPorId(Long id){
        Sucursal sucursal = repositorio.findById(id).orElseThrow(() -> new RuntimeException("No existe una sucursal con el id"+ id));
        return sucursal;
    }


    @Override
    public SucursalDTO actualizarSucursal(Long id, SucursalDTO sucursalDTO) {
        Sucursal sucursal= this.buscarSucursalPorId(id);

        sucursal.setNombre(sucursalDTO.getNombre());
        sucursal.setDireccion(sucursalDTO.getDireccion());

        return Mapper.toDTO(repositorio.save(sucursal));
    }

    @Override
    public void eliminarSucursal(Long id) {
        this.buscarSucursalPorId(id);
        repositorio.deleteById(id);

    }

}
