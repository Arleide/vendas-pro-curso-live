package com.techdevbrazil.vendaspro.controller;

import com.techdevbrazil.vendaspro.entity.Cliente;
import com.techdevbrazil.vendaspro.service.ClienteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.websocket.server.PathParam;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Cliente", description = "Operações de clientes")
@RequiredArgsConstructor
@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public ResponseEntity<Cliente> salvar(@RequestBody Cliente cliente) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(clienteService.salvar(cliente));
    }

    @Operation(description = "Listar todos os clientes")
    @GetMapping
    public ResponseEntity<List<Cliente>> listar() {
        return ResponseEntity.ok().body(clienteService.listar());
    }

    @GetMapping("/busca")
    public ResponseEntity<List<Cliente>> listarPorNome(@RequestParam("nome") String nome) {
        return ResponseEntity.ok().body(clienteService.listarPorNome(nome));
    }

    @GetMapping("/paginado")
    public ResponseEntity<Page<Cliente>> listarPorNomePaginado(@RequestParam("nome") String nome,
                                                               Pageable pageable) {
        return ResponseEntity.ok().body(clienteService.listarPorNome(nome, pageable));
    }

    @GetMapping("/{id}")
    public  ResponseEntity<Cliente> buscarPorId(@PathVariable Long id) {
        Cliente cliente = clienteService.buscarPorId(id);
        return cliente != null ?
                ResponseEntity.ok().body(cliente) : ResponseEntity.notFound().build();
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        clienteService.excluir(id);
    }

    @PutMapping("/{id}")
    public  ResponseEntity<Cliente> atualizar(@PathVariable Long id, @RequestBody Cliente cliente) {
        Cliente clienteSalvo = clienteService.atualizar(id, cliente);
        return clienteSalvo != null ? ResponseEntity.ok().body(cliente) : ResponseEntity.notFound().build();
    }

}
