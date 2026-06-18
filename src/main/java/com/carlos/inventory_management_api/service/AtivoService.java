package com.carlos.inventory_management_api.service;

import com.carlos.inventory_management_api.model.Ativo;
import com.carlos.inventory_management_api.repository.AtivoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AtivoService {

    private final AtivoRepository ativoRepository;

    public AtivoService(AtivoRepository ativoRepository) {
        this.ativoRepository = ativoRepository;
    }

    public List<Ativo> listarTodos() {
        return ativoRepository.findAll();
    }
}