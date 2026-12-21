package com.example.namhoalu.service;

import com.example.namhoalu.service.model.contracts.ContractsCreateRequestDTO;
import com.example.namhoalu.service.model.contracts.ContractsResponseDTO;
import com.example.namhoalu.service.model.contracts.ContractsSearchRequestDTO;
import com.example.namhoalu.service.model.contracts.ContractsUpdateRequestDTO;

import java.time.LocalDateTime;
import java.util.List;

public interface ContractsService {
    List<ContractsResponseDTO> findActiveContractsDynamic(ContractsSearchRequestDTO contractsSearchRequestDTO);

    ContractsResponseDTO findAContract(Integer id);

    List<ContractsResponseDTO> findInactiveContractsDynamic(ContractsSearchRequestDTO contractsSearchRequestDTO);

    ContractsResponseDTO createAContract(ContractsCreateRequestDTO contractsCreateRequestDTO);

    ContractsResponseDTO updateAContract(Integer id, ContractsUpdateRequestDTO contractsUpdateRequestDTO);

    ContractsResponseDTO liquidateAContract(Integer id, LocalDateTime ngayThanhLy);

    void deleteAContract(Integer id);
}
