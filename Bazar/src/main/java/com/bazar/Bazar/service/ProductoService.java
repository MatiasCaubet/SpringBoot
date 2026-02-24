package com.bazar.Bazar.service;


import com.bazar.Bazar.exceptions.NotFoundException;
import com.bazar.Bazar.model.Producto;
import com.bazar.Bazar.repository.IProductoRepository;
import com.bazar.Bazar.repository.IVentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ProductoService implements IProductoService {

    @Autowired
    private IProductoRepository repositorio;

    @Autowired
    private IVentaRepository repositorioVenta;

    @Override
    public Producto crearProducto(Producto producto) {
        return repositorio.save(producto);
    }


    @Override
    public List<Producto> listarProductos() {
        return repositorio.findAll();
    }

    @Override
    public Producto buscarProductoPorId(Long idProducto) {
        return repositorio.findById(idProducto).
                orElseThrow(() -> new NotFoundException("No se encontró el producto con el ID" + idProducto + " ."));
    }


    @Override
    public void eliminarProductoPorId(Long idProducto) {
        this.buscarProductoPorId(idProducto);
        repositorio.deleteById(idProducto);

    }

    @Override
    public Producto editarProductoPorId(Long idProducto, Producto producto) {
        Producto productoExistente = this.buscarProductoPorId(idProducto);


        productoExistente.setNombre(producto.getNombre());
        productoExistente.setMarca(producto.getMarca());
        productoExistente.setCosto(producto.getCosto());
        productoExistente.setCantidad(producto.getCantidad());

        //la asociación del producto a diferentes ventas se hace desde el service de venta con impacto en la tabla intermedia

        return repositorio.save(productoExistente);
    }


    @Override
    public List<Producto> buscarProductosConStockBajo() {
        List<Producto> productos = this.listarProductos();
        return productos.stream().filter(producto -> producto.getCantidad() < 5).toList();

    }

    public Producto reponerStock(Long idProducto, Double cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad a reponer debe ser mayor a 0");
        }
        Producto productoABuscar = this.buscarProductoPorId(idProducto);
        productoABuscar.setCantidad(cantidad + productoABuscar.getCantidad());

        return repositorio.save(productoABuscar);
    }


    public List<Producto> productosSinStock() {
        return repositorio.findByCantidad(0);
    }

    public List<Map<String, Object>> topProductosMasVendidos(Integer limit) {
        if (limit <= 0) limit = 5;

        List<Object[]> filas = repositorioVenta.rankingProductos(PageRequest.of(0, limit));

        return filas.stream().map(f -> {
            Map<String, Object> m = new HashMap<>();
            m.put("codigo", f[0]);
            m.put("nombre", f[1]);
            m.put("cantidadVentas", f[2]);
            return m;
        }).toList();
    }

}