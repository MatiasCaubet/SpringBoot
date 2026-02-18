package com.supermercado.supermercado.Controller;


import com.supermercado.supermercado.DTO.VentaDTO;
import com.supermercado.supermercado.Service.VentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ventas")
public class VentaController {
    @Autowired
    private VentaService ventaService;


    @GetMapping()
    public ResponseEntity <List<VentaDTO>> traerVentas(){
        return ResponseEntity.ok(ventaService.listarVentas());
    }

    @PostMapping()
    public ResponseEntity <VentaDTO> crearVenta(@RequestBody VentaDTO ventaDTO){
        return ResponseEntity.ok(ventaService.crearVenta(ventaDTO));
    }


    @PutMapping("{id}")
    public ResponseEntity<VentaDTO> modificarVenta(@PathVariable Long id, @RequestBody VentaDTO ventaDTO){
        return ResponseEntity.ok(ventaService.actualizarVenta(id, ventaDTO));

    }

    @DeleteMapping("{id}")
    public ResponseEntity<VentaDTO> eliminarVenta(@PathVariable Long id){
        ventaService.eliminarVenta(id);
        return ResponseEntity.ok().build();
    }

}
