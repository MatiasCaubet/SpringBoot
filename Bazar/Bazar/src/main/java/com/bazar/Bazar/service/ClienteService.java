package com.bazar.Bazar.service;

import com.bazar.Bazar.exceptions.NotFoundException;
import com.bazar.Bazar.model.Cliente;
import com.bazar.Bazar.repository.IClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService implements IClienteService{
    @Autowired
    private IClienteRepository repositorio;


    @Override
    public Cliente crearCliente(Cliente cliente) {
        return repositorio.save(cliente);
    }

    @Override
    public List<Cliente> traerClientes() {
        return repositorio.findAll();
    }

    @Override
    public Cliente buscarClientePorId(Long idCliente) {
        return repositorio.findById(idCliente).
                orElseThrow(()->new NotFoundException("No se encontró al cliente con el ID: " + idCliente));
    }

    @Override
    public void eliminarClientePorId(Long idCliente) {
        this.buscarClientePorId(idCliente);
        repositorio.deleteById(idCliente);

    }

    @Override
    public Cliente editarClientePorId(Long idCliente, Cliente cliente) {
        Cliente clienteExistente = this.buscarClientePorId(idCliente);

        clienteExistente.setNombre(cliente.getNombre());
        clienteExistente.setApellido(cliente.getApellido());
        clienteExistente.setDni(cliente.getDni());

        //no edito las compras asociadas al cliente ya que puede generar inconsistencias en la BD

        return repositorio.save(clienteExistente);

    }

}
