package com.example.namhoalu.repositories.customs;

import com.example.namhoalu.repositories.entity.ContractsEntity;
import com.example.namhoalu.service.model.contracts.ContractsSearchRequestDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ContractsRepositoryCustom {
    Page<ContractsEntity> findContractsDynamic(ContractsSearchRequestDTO contractsSearchRequestDTO, Pageable pageable);

}
