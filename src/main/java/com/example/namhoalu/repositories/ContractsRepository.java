package com.example.namhoalu.repositories;

import com.example.namhoalu.repositories.customs.ContractsRepositoryCustom;
import com.example.namhoalu.repositories.entity.ContractsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContractsRepository extends JpaRepository<ContractsEntity, Integer>, ContractsRepositoryCustom {
}
