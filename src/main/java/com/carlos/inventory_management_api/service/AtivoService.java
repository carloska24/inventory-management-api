package com.carlos.inventory_management_api.service;

import com.carlos.inventory_management_api.model.Ativo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AtivoService {

    public List<Ativo> listarAtivos() {
        return List.of(
                new Ativo(1L, "Notebook Dell Latitude", "Notebook", "PAT-001", "EM_USO", "Financeiro", "Mariana Souza"),
                new Ativo(2L, "Monitor LG 24 polegadas", "Monitor", "PAT-002", "DISPONIVEL", "Estoque TI", "Sem responsável"),
                new Ativo(3L, "Impressora HP LaserJet", "Impressora", "PAT-003", "MANUTENCAO", "Sala Técnica", "Carlos Pereira")
        );
    }
}