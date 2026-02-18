package com.supermercado.supermercado.Service;

import com.supermercado.supermercado.DTO.ProductoDTO;
import com.supermercado.supermercado.Exception.NotFoundException;
import com.supermercado.supermercado.Mapper.Mapper;
import com.supermercado.supermercado.Model.Producto;
import com.supermercado.supermercado.Repository.ProductoRepository;
import com.supermercado.supermercado.Repository.VentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;
import java.util.List;


@Service
public class ProductoService implements IProductoService {

    @Autowired
    private ProductoRepository repositorio;
    @Autowired
    private VentaRepository repositorioVenta;


    @Override
    public List<ProductoDTO> listarProductos() {
        return repositorio.findAll().stream().map(Mapper::toDTO).toList();
    }

    @Override
    public ProductoDTO crearProducto(ProductoDTO productoDTO) {
        var producto = Producto.builder()
                .nombre(productoDTO.getNombre())
                .categoria(productoDTO.getCategoria())
                .precio(productoDTO.getPrecio())
                .cantidad(productoDTO.getCantidad())
                .build();
        return Mapper.toDTO(repositorio.save(producto));
    }

    @Override
    public ProductoDTO actualizarProducto(Long id, ProductoDTO productoDTO) {
        var producto = repositorio.findById(id).orElseThrow(() -> new NotFoundException("No se encontró el producto buscado"));

        producto.setNombre(productoDTO.getNombre());
        producto.setCategoria(productoDTO.getCategoria());
        producto.setPrecio(productoDTO.getPrecio());
        producto.setCantidad(productoDTO.getCantidad());


        return Mapper.toDTO(repositorio.save(producto));
    }

    @Override
    public void eliminarProducto(Long id) {

        if (!repositorio.existsById(id)){
            throw new NotFoundException("No se encontro el producto buscado");
        }

        repositorio.deleteById(id);

    }

    @Override
    public ProductoDTO productoMasVendido(){

        var MasVendido =repositorioVenta.productoMasVendido(PageRequest.of(0,1));
        if (MasVendido.isEmpty()) return null;
        return Mapper.toDTO(MasVendido.getFirst());

    }
}
