package com.carlos.inventory_management_api.repository;

import com.carlos.inventory_management_api.model.Ativo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AtivoRepository extends JpaRepository<Ativo, Long> {

    List<Ativo> findByNomeContainingIgnoreCase(String nome);

    List<Ativo> findByCategoriaIgnoreCase(String categoria);

}