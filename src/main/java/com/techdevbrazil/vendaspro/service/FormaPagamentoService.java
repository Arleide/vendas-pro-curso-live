package com.techdevbrazil.vendaspro.service;

import com.techdevbrazil.vendaspro.entity.FormaPagamento;
import com.techdevbrazil.vendaspro.repository.FormaPagamentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class FormaPagamentoService {

    private final FormaPagamentoRepository formaPagamentoRepository;

    public FormaPagamento buscarPorId(Long id) {
        return formaPagamentoRepository.findById(id).orElse(null);
    }

    public List<FormaPagamento> listar() {
        return formaPagamentoRepository.findAll();
    }

    public FormaPagamento salvar(FormaPagamento formaPagamento) {
        return  formaPagamentoRepository.save(formaPagamento);
    }

    public  FormaPagamento atualizar(Long id, FormaPagamento formaPagamento) {
        FormaPagamento formaPagamentoExistente = buscarPorId(id);

        if (formaPagamentoExistente == null) {
            return  null;
        }

        formaPagamento.setId(id);
        return  formaPagamentoRepository.save(formaPagamento);
    }

    public  void excluir(Long id) {
        formaPagamentoRepository.deleteById(id);
    }

}
