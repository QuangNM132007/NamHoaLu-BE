package com.example.namhoalu.repositories;

import com.example.namhoalu.repositories.customs.WarehouseSlipDetailsRepositoryCustom;
import com.example.namhoalu.repositories.entity.WarehouseSlipDetailsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WarehouseSlipDetailsRepository extends JpaRepository<WarehouseSlipDetailsEntity, Integer>, WarehouseSlipDetailsRepositoryCustom {
}
