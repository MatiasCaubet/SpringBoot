package com.bazar.Bazar.service;

import com.bazar.Bazar.exceptions.NoStockException;
import com.bazar.Bazar.exceptions.NotFoundException;
import com.bazar.Bazar.model.Cliente;
import com.bazar.Bazar.model.Producto;
import com.bazar.Bazar.model.Venta;
import com.bazar.Bazar.repository.IClienteRepository;
import com.bazar.Bazar.repository.IProductoRepository;
import com.bazar.Bazar.repository.IVentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;



@Service
public class VentaService implements IVentaService {
    @Autowired
    private IVentaRepository repositorio;

    @Autowired
    private IProductoRepository repositorioProducto;

    @Autowired
    private IClienteRepository repositorioCliente;


    @Override
    public Venta crearVenta(Venta venta) {
        //Chequeo que exista el cliente que me viene en la venta. Si existe lo guardo en una variable, sino excepción

        Long idCliente = venta.getCliente().getIdCliente();
        Cliente clienteDb = repositorioCliente.findById(idCliente)
                .orElseThrow(() -> new NotFoundException("No se encontró el cliente con ID " + idCliente));

        //inicializo lista de productos

        List <Producto> productosDb= new LinkedList<>();

        //chequeo que exista cada producto de la venta. Si existe lo guardo en la lista de productos, sino excepción

        for (Producto p : venta.getProductos()) {
            Producto pDb = repositorioProducto.findById(p.getCodigo())
                    .orElseThrow(() -> new NotFoundException("No se encontró el producto con el ID " + p.getCodigo()));

            //Chequeo que la cantidad de productos sea de, al menos, una unidad. Sino no debería poder comprarse por falta de stock

            if (pDb.getCantidad() < 1){
                throw new NoStockException("No hay stock disponible del producto "+p.getCodigo());
            }

            //actualizo cantidad de cada producto y lo impacto en la base

            pDb.setCantidad(pDb.getCantidad()-1);
            productosDb.add(pDb);

            repositorioProducto.save(pDb);

        }


        //Me guardo los datos reconstruidos de la base a fin de evitar problemas de formato por objetos que vienen en formato json
        venta.setCliente(clienteDb);
        venta.setProductos(productosDb);

        return repositorio.save(venta);

    }

    @Override
    public List<Venta> listarVentas() {
        return repositorio.findAll();
    }

    @Override
    public Venta buscarVentaPorId(Long codigoVenta) {
        return repositorio.findById(codigoVenta).
                orElseThrow(()->new NotFoundException("No se encontró la venta con el ID: " + codigoVenta));
    }

    @Override
    public void eliminarVentaPorId(Long codigoVenta) {
        this.buscarVentaPorId(codigoVenta);
        repositorio.deleteById(codigoVenta);
    }

    @Override
    public Venta editarVentaPorId(Long codigoVenta, Venta venta) {
        Venta ventaExistente=this.buscarVentaPorId(codigoVenta);

        ventaExistente.setFecha(venta.getFecha());
        ventaExistente.setTotal(venta.getTotal());
        ventaExistente.setProductos(venta.getProductos());
        return repositorio.save(ventaExistente);
    }


    public List<Producto> devolverProductosDeVenta(Long codigoVenta) {
        Venta venta= this.buscarVentaPorId(codigoVenta);
        return venta.getProductos();
    }

    private List<Venta> buscarVentasPorFecha (LocalDate fecha) {
        List<Venta> ventasFecha= repositorio.findByFecha(fecha);
        if (ventasFecha.isEmpty()){
            throw new NotFoundException("No se encontró ventas en la fetch " + fecha);
        }
        return ventasFecha;

    }

    public Map<String, Object> resumenVentasPorDia(LocalDate fecha) {
        List<Venta> ventas = this.buscarVentasPorFecha(fecha);

        int cantidadVentas = ventas.size();
        double montoTotalVentasDelDia= ventas.stream().mapToDouble(Venta::getTotal).sum();

        Map<String, Object> resultado = new HashMap<>();
        resultado.put("fecha", fecha);
        resultado.put("cantidadVentas", cantidadVentas);
        resultado.put("montoTotalVentasDelDia", montoTotalVentasDelDia);
        return resultado;
    }

    private Map<String, Object> retornarClienteMayorVenta (Cliente cliente) {
        Map<String, Object> resultado = new HashMap<>();
        resultado.put("nombre",  cliente != null ? cliente.getNombre() : null);
        resultado.put("apellido", cliente != null ? cliente.getApellido() : null);
        return resultado;
    }

    public Map<String, Object> mayorVenta(){
        List<Venta> todasLasVentas=this.listarVentas();
        Venta mayorVenta= todasLasVentas.stream().max((v1,v2)->Double.compare(v1.getTotal(),v2.getTotal()))
                        .orElseThrow(() -> new NotFoundException("No hay ventas registradas"));

        Map<String, Object> resultado = new HashMap<>();

        int cantidadProductos=(mayorVenta.getProductos() == null) ? 0 :mayorVenta.getProductos().size();

        Map<String, Object> clienteMayorVenta = retornarClienteMayorVenta(mayorVenta.getCliente());

        resultado.put("codigoMayorVenta", mayorVenta.getCodigoVenta());
        resultado.put("montoMayorVenta", mayorVenta.getTotal());
        resultado.put("cantidadProductosMayorVenta", cantidadProductos);
        resultado.put("clienteMayorVenta",  clienteMayorVenta);

        return resultado;

    }


}
