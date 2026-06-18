package com.carlos.inventory_management_api.repository;

import com.carlos.inventory_management_api.model.Ativo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AtivoRepository extends JpaRepository<Ativo, Long> {
}