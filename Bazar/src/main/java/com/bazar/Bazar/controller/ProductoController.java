package com.bazar.Bazar.controller;


import com.bazar.Bazar.model.Producto;
import com.bazar.Bazar.service.IProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/bazar/productos")
public class ProductoController {

    @Autowired
    private IProductoService productoService;


    @PostMapping("/crear")
    public ResponseEntity<Producto> crearProducto(@RequestBody Producto producto) {
        return ResponseEntity.ok().body(productoService.crearProducto(producto));
    }


    @GetMapping
    public ResponseEntity<List<Producto>> listarProductos(){
        return ResponseEntity.ok().body(productoService.listarProductos());

    }

    @GetMapping("/{idProducto}")
    public ResponseEntity<Producto> buscarProductoPorId(@PathVariable Long idProducto){
        return ResponseEntity.ok().body(productoService.buscarProductoPorId(idProducto));
    }

    @PutMapping("/editar/{idProducto}")
    public ResponseEntity<Producto> editarProductoPorId(@PathVariable Long idProducto,@RequestBody Producto producto) {
        return ResponseEntity.ok().body(productoService.editarProductoPorId(idProducto, producto));

    }

    @DeleteMapping("/eliminar/{idProducto}")
    public ResponseEntity<Void> eliminarProductoPorId (@PathVariable Long idProducto){
        productoService.eliminarProductoPorId(idProducto);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/stock_bajo")
    public ResponseEntity<List<Producto>> buscarProductosConStockBajo(){
        return ResponseEntity.ok().body(productoService.buscarProductosConStockBajo());
    }

    @PutMapping("/reponer/{idProducto}")
    public ResponseEntity<Producto> reponerStock(@PathVariable Long idProducto, @RequestParam double cantidad)
     {
        return ResponseEntity.ok(productoService.reponerStock(idProducto, cantidad));
    }

    @GetMapping("/sin_stock")
    public ResponseEntity<List<Producto>> ProductosSinStock() {
        return ResponseEntity.ok(productoService.productosSinStock());
    }

    @GetMapping("/top")
    public ResponseEntity<List<Map<String, Object>>> topProductos(@RequestParam int limit) {
        return ResponseEntity.ok(productoService.topProductosMasVendidos(limit));
    }





}
