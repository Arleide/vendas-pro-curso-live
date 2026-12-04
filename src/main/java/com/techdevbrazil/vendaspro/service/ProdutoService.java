package com.techdevbrazil.vendaspro.service;

import com.techdevbrazil.vendaspro.entity.Categoria;
import com.techdevbrazil.vendaspro.entity.Produto;
import com.techdevbrazil.vendaspro.repository.ProdutoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;
    private final CategoriaService categoriaService;

    public List<Produto> listar() {
        return produtoRepository.findAll();
    }


    public Produto salvar(Produto produto) {

        Long catId = produto.getCategoria().getId();

        Categoria categoria = categoriaService.buscarPorId(catId);

        if (categoria == null) {
            throw new RuntimeException("Categoria informada não existe");
        }


        return produtoRepository.save(produto);
    }

}
