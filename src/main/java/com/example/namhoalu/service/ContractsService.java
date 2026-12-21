package com.example.namhoalu.service;

import com.example.namhoalu.service.model.contracts.ContractsResponseDTO;
import com.example.namhoalu.service.model.contracts.ContractsSearchRequestDTO;

import java.util.List;

public interface ContractsService {
    List<ContractsResponseDTO> findContractsDynamic(ContractsSearchRequestDTO contractsSearchRequestDTO);
}
