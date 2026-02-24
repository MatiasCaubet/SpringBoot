package com.bazar.Bazar.controller;

import com.bazar.Bazar.model.Cliente;
import com.bazar.Bazar.service.IClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bazar/clientes")
public class ClienteController {

    @Autowired
    private IClienteService clienteService;

    @PostMapping("/crear")
    public ResponseEntity<Cliente> crearCliente(@RequestBody Cliente cliente) {
        return ResponseEntity.ok().body(clienteService.crearCliente(cliente));
    }

    @GetMapping
    public ResponseEntity<List<Cliente>> listarClientes() {
        return ResponseEntity.ok().body(clienteService.traerClientes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> buscarClientePorId (@PathVariable Long id) {
        return ResponseEntity.ok().body(clienteService.buscarClientePorId(id));
    }


    @PutMapping("/editar/{id}")
    public ResponseEntity<Cliente> editarClientePorId(@PathVariable Long id, @RequestBody Cliente cliente) {
        return ResponseEntity.ok().body(clienteService.editarClientePorId(id, cliente));
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<Void> eliminarClientePorId (@PathVariable Long id) {
        clienteService.eliminarClientePorId(id);
        return ResponseEntity.noContent().build();
    }



}
