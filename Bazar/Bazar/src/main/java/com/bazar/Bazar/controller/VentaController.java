package com.bazar.Bazar.controller;


import com.bazar.Bazar.model.Producto;
import com.bazar.Bazar.model.Venta;
import com.bazar.Bazar.service.IVentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/bazar/ventas")
public class VentaController {

    @Autowired
    private IVentaService ventaService;



    @PostMapping("/crear")
    public ResponseEntity<Venta> crearProducto(@RequestBody Venta venta) {
        return ResponseEntity.ok().body(ventaService.crearVenta(venta));
    }


    @GetMapping
    public ResponseEntity<List<Venta>> listarVentas(){
        return ResponseEntity.ok().body(ventaService.listarVentas());

    }


    @GetMapping("/{codigoVenta}")
    public ResponseEntity<Venta> traerVentaPorId(@PathVariable Long codigoVenta){
        return ResponseEntity.ok().body(ventaService.buscarVentaPorId(codigoVenta));
    }

    @PutMapping("/editar/{codigoVenta}")
    public ResponseEntity<Venta> editarVentaporId(@PathVariable Long codigoVenta,@RequestBody Venta venta) {
        return ResponseEntity.ok().body(ventaService.editarVentaPorId(codigoVenta, venta));

    }

    @DeleteMapping("/eliminar/{codigoVenta}")
    public ResponseEntity<Void> eliminarVentaPorId (@PathVariable Long codigoVenta){
        ventaService.eliminarVentaPorId(codigoVenta);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/productos/{codigoVenta}")
    public ResponseEntity<List<Producto>> devolverProductosDeVenta(Long codigoVenta) {
        return ResponseEntity.ok().body(ventaService.devolverProductosDeVenta(codigoVenta));
    }

    @GetMapping("{fechaVenta}")
    public ResponseEntity<Map<String, Object>> buscarProductosPorFecha(@PathVariable LocalDate fechaVenta   ) {
        return ResponseEntity.ok().body(ventaService.resumenVentasPorDia(fechaVenta));

    }

    @GetMapping("/mayor_venta")
    public ResponseEntity<Map<String, Object>> mayorVenta(){
        return ResponseEntity.ok().body(ventaService.mayorVenta());
    }



}
