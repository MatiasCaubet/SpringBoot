package com.supermercado.supermercado.Service;

import com.supermercado.supermercado.DTO.DetalleVentaDTO;
import com.supermercado.supermercado.DTO.VentaDTO;
import com.supermercado.supermercado.Exception.IllegalArgumentException;
import com.supermercado.supermercado.Exception.NotFoundException;
import com.supermercado.supermercado.Mapper.Mapper;
import com.supermercado.supermercado.Model.DetalleVenta;
import com.supermercado.supermercado.Model.Producto;
import com.supermercado.supermercado.Model.Sucursal;
import com.supermercado.supermercado.Model.Venta;
import com.supermercado.supermercado.Repository.ProductoRepository;
import com.supermercado.supermercado.Repository.SucursalRepository;
import com.supermercado.supermercado.Repository.VentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.LinkedList;
import java.util.List;

@Service
public class VentaService implements IVentaService {

    @Autowired
    private VentaRepository repositorioVenta;
    @Autowired
    private ProductoRepository repositorioProducto;
    @Autowired
    private SucursalRepository repositorioSucursal;


    @Override
    public List<VentaDTO> listarVentas() {
        List<Venta> ventas = repositorioVenta.findAll();
        List<VentaDTO> ventasDTO = new LinkedList<>();
        VentaDTO dtoVenta;
        for (Venta venta : ventas) {
            dtoVenta = Mapper.toDTO(venta);
            ventasDTO.add(dtoVenta);
        }

        return ventasDTO;
    }

    @Override
    public VentaDTO crearVenta(VentaDTO venta) {
        if (venta== null) throw new IllegalArgumentException("No existe ninguna venta");
        if (venta.getSucursalId() == null) throw new IllegalArgumentException("No existe ninguna sucursal asociada a la venta");
        if (venta.getDetalleVentas() == null) throw new IllegalArgumentException("No existe ninguna detalle de venta asociado a la venta");

        Sucursal sucursal = repositorioSucursal.findById(venta.getSucursalId()).orElse(null);
        if (sucursal==null) throw new NotFoundException("No se encontró la sucursal asociada a la venta");

        Venta vent = new Venta();
        vent.setId(venta.getId());
        vent.setFecha(venta.getFecha());
        vent.setEstado(venta.getEstado());
        vent.setSucursal(sucursal);
        vent.setTotal(venta.getTotal());

        List <DetalleVenta> detalles = new LinkedList<>();

        Producto producto;
        for (DetalleVentaDTO detalle: venta.getDetalleVentas()){
            producto= repositorioProducto.findByNombre(detalle.getNombre()).orElse(null);
            if (producto== null){
                throw new NotFoundException("No existe el producto asociado");
            }
            DetalleVenta detalleVenta = new DetalleVenta();
            detalleVenta.setId(detalle.getId());
            detalleVenta.setProducto(producto);
            detalleVenta.setCantidad(detalle.getCantidad());
            detalleVenta.setPrecio(detalle.getPrecio());
            detalleVenta.setVenta(vent);

            detalles.add(detalleVenta);

        }

        vent.setDetalle(detalles);

        return Mapper.toDTO(repositorioVenta.save(vent));


    }

    private Venta buscarVentaPorId(Long id){
        return repositorioVenta.findById(id).orElseThrow(() -> new NotFoundException("No existe una venta con el id "+ id));
    }

    @Override
    public VentaDTO actualizarVenta(Long id, VentaDTO venta) {
        Venta v = buscarVentaPorId(id);

        if (venta.getFecha()!=null) v.setFecha(venta.getFecha());
        if (venta.getEstado()!=null) v.setEstado(venta.getEstado());
        if (venta.getTotal()!=null) v.setTotal(venta.getTotal());

        if (venta.getSucursalId()!=null){
            Sucursal sucursal= repositorioSucursal.findById(venta.getSucursalId()).orElse((null));
            if (sucursal==null){
                throw new NotFoundException("la sucursal asociada a la venta no existe");
            }
            v.setSucursal(sucursal);
        }
        return Mapper.toDTO(repositorioVenta.save(v));

    }

    @Override
    public void eliminarVenta(Long id) {
        this.buscarVentaPorId(id);
        repositorioVenta.deleteById(id);
        }

    }


