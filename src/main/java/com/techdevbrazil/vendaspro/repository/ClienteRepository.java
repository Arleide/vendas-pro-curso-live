package com.techdevbrazil.vendaspro.repository;

import com.techdevbrazil.vendaspro.entity.Cliente;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    List<Cliente> findByNomeContainingIgnoreCase(String nome);

    Page<Cliente> findByNomeContainingIgnoreCase(String nome,
                                                 Pageable pageable);

}
