package com.example.namhoalu.repositories;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import com.example.namhoalu.repositories.customs.RoutesRepositoryCustom;
import com.example.namhoalu.repositories.entity.RoutesEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoutesRepository extends JpaRepository<RoutesEntity, Integer>, RoutesRepositoryCustom {
    Optional<RoutesEntity> findByIdAndStatus(Integer id, ActiveInactiveStatus activeInactiveStatus);
}
