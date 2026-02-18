package com.supermercado.supermercado.Service;

import com.supermercado.supermercado.DTO.ProductoDTO;
import com.supermercado.supermercado.Model.Producto;

import java.util.List;

public interface IProductoService {

    public List<ProductoDTO> listarProductos();

    public ProductoDTO crearProducto (ProductoDTO productoDTO);

    public ProductoDTO actualizarProducto (Long id, ProductoDTO productoDTO);

    public void eliminarProducto(Long id);

    public ProductoDTO productoMasVendido ();
}
