package com.carlos.inventory_management_api.service;

import com.carlos.inventory_management_api.model.Ativo;
import com.carlos.inventory_management_api.repository.AtivoRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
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

    public Page<Ativo> listarPaginado(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return ativoRepository.findAll(pageable);
    }

    public Ativo buscarPorId(Long id) {
        return ativoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ativo não encontrado"));
    }

    public List<Ativo> buscarPorNome(String nome) {
        return ativoRepository.findByNomeContainingIgnoreCase(nome);
    }

    public List<Ativo> buscarPorCategoria(String categoria) {
        return ativoRepository.findByCategoriaIgnoreCase(categoria);
    }

    public Ativo cadastrar(Ativo ativo) {
        return ativoRepository.save(ativo);
    }

    public Ativo atualizar(Long id, Ativo ativoAtualizado) {

        Ativo ativo = buscarPorId(id);

        ativo.setNome(ativoAtualizado.getNome());
        ativo.setCategoria(ativoAtualizado.getCategoria());
        ativo.setPatrimonio(ativoAtualizado.getPatrimonio());
        ativo.setStatus(ativoAtualizado.getStatus());
        ativo.setLocalizacao(ativoAtualizado.getLocalizacao());
        ativo.setResponsavel(ativoAtualizado.getResponsavel());

        return ativoRepository.save(ativo);
    }

    public void deletar(Long id) {
        Ativo ativo = buscarPorId(id);
        ativoRepository.delete(ativo);
    }
}