package com.example.namhoalu.repositories;

import com.example.namhoalu.repositories.customs.RoutesRepositoryCustom;
import com.example.namhoalu.repositories.entity.RoutesEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoutesRepository extends JpaRepository<RoutesEntity, Integer>, RoutesRepositoryCustom {
}
