package com.programacao.web.fatec.api_fatec.controller;

import org.springframework.web.bind.annotation.RestController;

import com.programacao.web.fatec.api_fatec.domain.cliente.ClienteRepository;
import com.programacao.web.fatec.api_fatec.entities.Cliente;

import jakarta.annotation.PostConstruct;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;





@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    @Autowired
    private ClienteRepository clienteRepository;

    // Usada apenas para testes, o ideal é essa classe nem existir
    @PostConstruct
    public void dadosIniciais(){
        clienteRepository.save(new Cliente(null, "Luiz", "Rua das Flores"));
        clienteRepository.save(new Cliente(null, "Jair", "Rua Jair Barth"));
        clienteRepository.save(new Cliente(null, "Gilson", "Rua Expedicionarios"));
    }

    // Criado um endpoint para mostrar lista de cliente
    @GetMapping("/listarClientes")
    public List<Cliente> listarClientes() {
        return clienteRepository.findAll();
    }
    

    @GetMapping("/testeCliente1") //-> /api/clientes/testeCliente1
    public String testeCliente() {
        return "Teste Client";
    }

    @GetMapping("/testeCliente2/{nome}") //-> /api/clientes/testeCliente2/
    public String testeCliente2(@PathVariable String nome) {
        return nome;
    }

    @PostMapping("")
    public Cliente createCliente(@RequestBody Cliente cliente) {
        cliente.setId(null);
        return clienteRepository.save(cliente);
    }

    @DeleteMapping("/{id}")
    public String deletarCliente(@PathVariable Long id){
        // Forma mais simples
        //clienteRepository.deleteById(id);

        // Segunda forma
        Optional<Cliente> clienteEncontrado = clienteRepository.findById(id);
        if(clienteEncontrado.isPresent()){
            clienteRepository.deleteById(id);
            return "Cliente deletado";
        }else{
            return "Cliente não encontrado";
        }
    }

    @PutMapping("/{id}")
    public String alterarCliente(@PathVariable Long id, @RequestBody Cliente entity) {
        //TODO: process PUT request
        // Design Pattern Returning Early, retorna o "else" o quanto antes
        // evitando que rode código "a toa" caso não encontre o id
        Optional<Cliente> clienteEncontrado = clienteRepository.findById(id);
        if(!clienteEncontrado.isPresent()){
            return String.format("Não encontrado o id: %s", id);
        }
        
        entity.setId(id);
        clienteRepository.save(entity);
        return "Cliente alterado";
    }
    
}
