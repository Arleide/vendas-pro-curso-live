package com.techdevbrazil.vendaspro.service;

import com.techdevbrazil.vendaspro.entity.Categoria;
import com.techdevbrazil.vendaspro.repository.CategoriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class CategoriaService {

    private  final CategoriaRepository categoriaRepository;

    public List<Categoria> listar()  {
        return categoriaRepository.findAll();
    }

    public Categoria buscarPorId(Long id) {
        return  categoriaRepository.findById(id).orElse(null);
    }

    public Categoria salvar(Categoria categoria) {
        return  categoriaRepository.save(categoria);
    }

    public  Categoria atualizar(Long id, Categoria categoria) {
        Categoria categoriaExistente = buscarPorId(id);

        if (categoriaExistente == null) {
            return  null;
        }

        categoria.setId(id);
        return  categoriaRepository.save(categoria);
    }

    public void excluir(Long id) {
        categoriaRepository.deleteById(id);
    }

}
