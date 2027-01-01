package com.example.namhoalu.repositories;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import com.example.namhoalu.repositories.entity.OrderDetailsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OrderDetailsRepository extends JpaRepository<OrderDetailsEntity, Integer> {
    Optional<OrderDetailsEntity> findByIdAndStatus(Integer id, ActiveInactiveStatus status);
}
