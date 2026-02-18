package com.supermercado.supermercado.Controller;


import com.supermercado.supermercado.DTO.ProductoDTO;
import com.supermercado.supermercado.Mapper.Mapper;
import com.supermercado.supermercado.Repository.VentaRepository;
import com.supermercado.supermercado.Service.IProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Pageable;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {
    @Autowired
    private IProductoService productoService;


    @GetMapping()
    public ResponseEntity<List<ProductoDTO>> traerProductos() {
        return ResponseEntity.ok(productoService.listarProductos());
    }

    @PostMapping()
    public ResponseEntity<ProductoDTO> crearProducto(@RequestBody ProductoDTO productoDTO) {
        return ResponseEntity.ok(productoService.crearProducto(productoDTO));
    }


    @PutMapping("/{id}")
    public ResponseEntity<ProductoDTO> modificarProducto(@PathVariable Long id, @RequestBody ProductoDTO productoDTO) {
        return ResponseEntity.ok(productoService.actualizarProducto(id, productoDTO));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void>  eliminarProducto(@PathVariable Long id) {
        productoService.eliminarProducto(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/estadisticas/producto-mas-vendido")
    public ResponseEntity<ProductoDTO> productoMasVendido() {
        var resultado = productoService.productoMasVendido();
        if (resultado==null) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(resultado);
    }


}
