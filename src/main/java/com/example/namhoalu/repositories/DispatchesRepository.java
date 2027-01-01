package com.example.namhoalu.repositories;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import com.example.namhoalu.repositories.entity.DispatchesEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DispatchesRepository extends JpaRepository<DispatchesEntity, String> {
    Optional<DispatchesEntity> findByIdAndStatus(String id, ActiveInactiveStatus status);
}
