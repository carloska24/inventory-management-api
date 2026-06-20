package com.carlos.inventory_management_api.controller;

import com.carlos.inventory_management_api.model.Ativo;
import com.carlos.inventory_management_api.service.AtivoService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class AtivoController {

    private final AtivoService ativoService;

    public AtivoController(AtivoService ativoService) {
        this.ativoService = ativoService;
    }

    @GetMapping("/ativos")
    public List<Ativo> listarAtivos() {
        return ativoService.listarTodos();
    }

    @GetMapping("/ativos/busca")
    public List<Ativo> buscarPorNome(@RequestParam String nome) {
        return ativoService.buscarPorNome(nome);
    }

    @GetMapping("/ativos/categoria")
    public List<Ativo> buscarPorCategoria(@RequestParam String categoria) {
        return ativoService.buscarPorCategoria(categoria);
    }

    @GetMapping("/ativos/{id}")
    public Ativo buscarAtivoPorId(@PathVariable Long id) {
        return ativoService.buscarPorId(id);
    }

    @PostMapping("/ativos")
    public Ativo cadastrarAtivo(@Valid @RequestBody Ativo ativo) {
        return ativoService.cadastrar(ativo);
    }

    @PutMapping("/ativos/{id}")
    public Ativo atualizarAtivo(@PathVariable Long id,
                                @Valid @RequestBody Ativo ativo) {
        return ativoService.atualizar(id, ativo);
    }

    @DeleteMapping("/ativos/{id}")
    public void deletarAtivo(@PathVariable Long id) {
        ativoService.deletar(id);
    }
}