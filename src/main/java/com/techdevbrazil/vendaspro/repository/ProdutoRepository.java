package com.techdevbrazil.vendaspro.repository;

import com.techdevbrazil.vendaspro.entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

}
