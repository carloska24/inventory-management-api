package com.carlos.inventory_management_api.controller;

import com.carlos.inventory_management_api.model.Ativo;
import com.carlos.inventory_management_api.service.AtivoService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class AtivoController {

    private final AtivoService ativoService;

    public AtivoController(AtivoService ativoService) {
        this.ativoService = ativoService;
    }

    @GetMapping("/ativos")
    public ResponseEntity<List<Ativo>> listarAtivos() {
        return ResponseEntity.ok(ativoService.listarTodos());
    }

    @GetMapping("/ativos/paginado")
    public ResponseEntity<Page<Ativo>> listarPaginado(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        return ResponseEntity.ok(
                ativoService.listarPaginado(page, size)
        );
    }

    @GetMapping("/ativos/busca")
    public ResponseEntity<List<Ativo>> buscarPorNome(
            @RequestParam String nome) {

        return ResponseEntity.ok(
                ativoService.buscarPorNome(nome)
        );
    }

    @GetMapping("/ativos/categoria")
    public ResponseEntity<List<Ativo>> buscarPorCategoria(
            @RequestParam String categoria) {

        return ResponseEntity.ok(
                ativoService.buscarPorCategoria(categoria)
        );
    }

    @GetMapping("/ativos/{id}")
    public ResponseEntity<Ativo> buscarAtivoPorId(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                ativoService.buscarPorId(id)
        );
    }

    @PostMapping("/ativos")
    public ResponseEntity<Ativo> cadastrarAtivo(
            @Valid @RequestBody Ativo ativo) {

        Ativo novoAtivo = ativoService.cadastrar(ativo);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(novoAtivo);
    }

    @PutMapping("/ativos/{id}")
    public ResponseEntity<Ativo> atualizarAtivo(
            @PathVariable Long id,
            @Valid @RequestBody Ativo ativo) {

        return ResponseEntity.ok(
                ativoService.atualizar(id, ativo)
        );
    }

    @DeleteMapping("/ativos/{id}")
    public ResponseEntity<Void> deletarAtivo(
            @PathVariable Long id) {

        ativoService.deletar(id);

        return ResponseEntity.noContent().build();
    }
}