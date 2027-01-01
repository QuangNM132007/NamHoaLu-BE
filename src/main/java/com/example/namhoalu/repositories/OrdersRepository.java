package com.example.namhoalu.repositories;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import com.example.namhoalu.repositories.customs.OrdersRepositoryCustom;
import com.example.namhoalu.repositories.entity.OrdersEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OrdersRepository extends JpaRepository<OrdersEntity, String>, OrdersRepositoryCustom {
    Optional<OrdersEntity> findByIdAndStatus(String id, ActiveInactiveStatus status);
}
