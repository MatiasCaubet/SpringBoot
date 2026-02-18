package com.supermercado.supermercado.Controller;


import com.supermercado.supermercado.DTO.ProductoDTO;
import com.supermercado.supermercado.DTO.SucursalDTO;
import com.supermercado.supermercado.Service.SucursalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sucursales")
public class SucursalController {
    @Autowired
    private SucursalService sucursalService;

    @GetMapping()
    public ResponseEntity<List<SucursalDTO>> obtenerSucursales(){
        return ResponseEntity.ok(sucursalService.listarSucursales());
    }

    @PostMapping()
    public ResponseEntity<SucursalDTO> crearSucursal(@RequestBody SucursalDTO sucursalDTO){
        return ResponseEntity.ok(sucursalService.crearSucursal(sucursalDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SucursalDTO> actualizarProducto(@PathVariable Long id, @RequestBody SucursalDTO sucursalDTO){
        return ResponseEntity.ok(sucursalService.actualizarSucursal(id, sucursalDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<SucursalDTO> eliminarSucursal(@PathVariable Long id){
        sucursalService.eliminarSucursal(id);
        return ResponseEntity.ok().build();
    }
}
