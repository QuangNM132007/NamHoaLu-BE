package com.example.namhoalu.repositories;

import com.example.namhoalu.repositories.entity.VehiclesEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehiclesRepository extends JpaRepository<VehiclesEntity, String> {
}
