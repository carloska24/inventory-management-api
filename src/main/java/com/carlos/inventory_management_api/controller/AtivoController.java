package com.carlos.inventory_management_api.controller;

import com.carlos.inventory_management_api.model.Ativo;
import com.carlos.inventory_management_api.service.AtivoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class AtivoController {

    private final AtivoService ativoService;

    public AtivoController(AtivoService ativoService) {
        this.ativoService = ativoService;
    }

    @GetMapping("/ativos")
    public List<Ativo> listarAtivos() {
        return ativoService.listarAtivos();
    }
}