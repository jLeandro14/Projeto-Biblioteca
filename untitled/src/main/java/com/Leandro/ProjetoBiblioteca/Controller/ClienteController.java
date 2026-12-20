package com.Leandro.ProjetoBiblioteca.Controller;

import com.Leandro.ProjetoBiblioteca.Model.Cliente;
import com.Leandro.ProjetoBiblioteca.Service.ClienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ClienteController {

    private ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

@GetMapping("/clientes")
public List<Cliente> clientes(){
        return clienteService.listarClientes();
    }

@GetMapping("/clientes/{id}")
    public Cliente buscarId(@PathVariable int id){
        return clienteService.buscarId(id);
}

@PostMapping("/clientes")
public Cliente cliente(@RequestBody Cliente cliente){
        return clienteService.adicionarCliente(cliente);
}

@DeleteMapping("{id}")
    public void removerCliente(@PathVariable int id){
        clienteService.removerCliente(id);
}

@PutMapping("{id}")
    public Cliente atualizarCliente(@PathVariable int id, @RequestBody Cliente cliente){
        return clienteService.atualizarEndereco(id, cliente.getEndereco().getCep(), cliente.getEndereco().getNumero()
        , cliente.getEndereco().getComplemento());
}

}

