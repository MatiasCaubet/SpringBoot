package com.bazar.Bazar.service;

import com.bazar.Bazar.model.Cliente;

import java.util.List;

public interface IClienteService {

    public Cliente crearCliente(Cliente cliente);

    public List<Cliente> traerClientes();

    public Cliente buscarClientePorId(Long codigo_venta);

    public void eliminarClientePorId(Long idCliente);

    public Cliente editarClientePorId(Long idCliente, Cliente cliente);

}
