package com.techdevbrazil.vendaspro.controller;

import com.techdevbrazil.vendaspro.entity.FormaPagamento;
import com.techdevbrazil.vendaspro.service.FormaPagamentoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Formas Pagamento")
@RequiredArgsConstructor
@RestController
@RequestMapping("formas-pagamento")
public class FormaPagamentoController {

    private final FormaPagamentoService formaPagamentoService;

    @GetMapping
    public ResponseEntity<List<FormaPagamento>> listar() {
        return ResponseEntity.ok(formaPagamentoService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FormaPagamento> buscar(@PathVariable Long id) {
        FormaPagamento formaPagamento = formaPagamentoService.buscarPorId(id);
        return formaPagamento != null ? ResponseEntity.ok(formaPagamento) : ResponseEntity.notFound().build();
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public ResponseEntity<FormaPagamento> salvar(@RequestBody FormaPagamento formaPagamento) {
        return ResponseEntity.status(HttpStatus.CREATED).body(formaPagamentoService.salvar(formaPagamento));
    }

    @PutMapping("/{id}")
    public ResponseEntity<FormaPagamento> atualizar(@PathVariable Long id, @RequestBody FormaPagamento forma) {
        FormaPagamento registroAtualizado = formaPagamentoService.atualizar(id, forma);
        return registroAtualizado != null ? ResponseEntity.ok(registroAtualizado) : ResponseEntity.notFound().build();
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void  remover(@PathVariable Long id) {
        formaPagamentoService.excluir(id);
    }

}
