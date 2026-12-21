package com.example.namhoalu.repositories.customs;

import com.example.namhoalu.repositories.entity.ContractsEntity;
import com.example.namhoalu.service.model.contracts.ContractsSearchRequestDTO;

import java.util.List;

public interface ContractsRepositoryCustom {
    List<ContractsEntity> findContractsDynamic(ContractsSearchRequestDTO contractsSearchRequestDTO);
}
