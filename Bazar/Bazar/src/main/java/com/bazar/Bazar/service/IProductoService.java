package com.bazar.Bazar.service;

import com.bazar.Bazar.model.Producto;


import java.util.List;
import java.util.Map;

public interface IProductoService {

    public Producto crearProducto(Producto producto);

    public List<Producto> listarProductos();

    public Producto buscarProductoPorId(Long idProducto);

    public void eliminarProductoPorId(Long idProducto);

    public Producto editarProductoPorId(Long idProducto, Producto producto);

    public List<Producto> buscarProductosConStockBajo();

    public Producto reponerStock (Long idProducto, Double cantidad);

    public List<Producto> productosSinStock();

    public List<Map<String, Object>> topProductosMasVendidos(Integer cantidad);

}
