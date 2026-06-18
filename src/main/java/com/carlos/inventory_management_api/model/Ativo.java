package com.carlos.inventory_management_api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "ativos")
public class Ativo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String categoria;
    private String patrimonio;
    private String status;
    private String localizacao;
    private String responsavel;

    public Ativo() {
    }

    public Ativo(Long id, String nome, String categoria, String patrimonio, String status, String localizacao, String responsavel) {
        this.id = id;
        this.nome = nome;
        this.categoria = categoria;
        this.patrimonio = patrimonio;
        this.status = status;
        this.localizacao = localizacao;
        this.responsavel = responsavel;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getPatrimonio() {
        return patrimonio;
    }

    public String getStatus() {
        return status;
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public String getResponsavel() {
        return responsavel;
    }
}