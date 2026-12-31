package com.example.namhoalu.repositories;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import com.example.namhoalu.repositories.customs.WarehouseSlipsRepositoryCustom;
import com.example.namhoalu.repositories.entity.WarehouseSlipsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WarehouseSlipsRepository extends JpaRepository<WarehouseSlipsEntity, String>, WarehouseSlipsRepositoryCustom {
    Optional<WarehouseSlipsEntity> findByIdAndStatus(String id, ActiveInactiveStatus status);
}
