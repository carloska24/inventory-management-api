package com.carlos.inventory_management_api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "ativos")
public class Ativo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nome é obrigatório")
    @Size(min = 3, max = 255, message = "Nome deve ter entre 3 e 255 caracteres")
    private String nome;

    @NotBlank(message = "Categoria é obrigatória")
    private String categoria;

    @NotBlank(message = "Patrimônio é obrigatório")
    private String patrimonio;

    @NotBlank(message = "Status é obrigatório")
    private String status;

    @NotBlank(message = "Localização é obrigatória")
    private String localizacao;

    @NotBlank(message = "Responsável é obrigatório")
    private String responsavel;

    public Ativo() {
    }

    public Ativo(Long id, String nome, String categoria, String patrimonio,
                 String status, String localizacao, String responsavel) {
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

    public void setId(Long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public void setPatrimonio(String patrimonio) {
        this.patrimonio = patrimonio;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }

    public void setResponsavel(String responsavel) {
        this.responsavel = responsavel;
    }
}