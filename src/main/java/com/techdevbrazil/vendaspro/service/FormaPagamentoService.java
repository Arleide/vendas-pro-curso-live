package com.techdevbrazil.vendaspro.service;

import com.techdevbrazil.vendaspro.repository.FormaPagamentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class FormaPagamentoService {

    private final FormaPagamentoRepository formaPagamentoRepository;



}
