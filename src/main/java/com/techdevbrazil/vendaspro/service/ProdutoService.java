package com.techdevbrazil.vendaspro.service;

import com.techdevbrazil.vendaspro.entity.Produto;
import com.techdevbrazil.vendaspro.repository.ProdutoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public List<Produto> listar() {
        return produtoRepository.findAll();
    }

}
