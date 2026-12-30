package com.example.namhoalu.service;

import com.example.namhoalu.service.model.contracts.ContractsCreateRequestDTO;
import com.example.namhoalu.service.model.contracts.ContractsResponseDTO;
import com.example.namhoalu.service.model.contracts.ContractsSearchRequestDTO;
import com.example.namhoalu.service.model.contracts.ContractsUpdateRequestDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;

public interface ContractsService {
    Page<ContractsResponseDTO> findActiveContractsDynamic(ContractsSearchRequestDTO contractsSearchRequestDTO, Pageable pageable);

    ContractsResponseDTO findAContract(Integer id);

    Page<ContractsResponseDTO> findInactiveContractsDynamic(ContractsSearchRequestDTO contractsSearchRequestDTO, Pageable pageable);

    Page<ContractsResponseDTO> findLiquidatedContract(Pageable pageable);

    ContractsResponseDTO createAContract(ContractsCreateRequestDTO contractsCreateRequestDTO);

    ContractsResponseDTO updateAContract(Integer id, ContractsUpdateRequestDTO contractsUpdateRequestDTO);

    ContractsResponseDTO liquidateAContract(Integer id, LocalDateTime ngayThanhLy);

    void deleteAContract(Integer id);


}
