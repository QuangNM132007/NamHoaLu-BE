package com.example.namhoalu.repositories;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import com.example.namhoalu.repositories.customs.VehiclesRepositoryCustom;
import com.example.namhoalu.repositories.entity.VehiclesEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface VehiclesRepository extends JpaRepository<VehiclesEntity, String>, VehiclesRepositoryCustom {
    Optional<VehiclesEntity> findBySoXeAndStatus(String soXe, ActiveInactiveStatus activeInactiveStatus);

    boolean existsBySoXeAndStatus(String soXe, ActiveInactiveStatus activeInactiveStatus);
}
