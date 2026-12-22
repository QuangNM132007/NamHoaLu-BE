package com.example.namhoalu.api.users;

import com.example.namhoalu.service.ContractsService;
import com.example.namhoalu.service.model.contracts.ContractsCreateRequestDTO;
import com.example.namhoalu.service.model.contracts.ContractsResponseDTO;
import com.example.namhoalu.service.model.contracts.ContractsSearchRequestDTO;
import com.example.namhoalu.service.model.contracts.ContractsUpdateRequestDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
public class ContractsApi {

    @Autowired
    private ContractsService contractsService;

    @GetMapping("/api/users/contracts")
    public ResponseEntity<Page<ContractsResponseDTO>> getActiveContractsDynamic(ContractsSearchRequestDTO contractsSearchRequestDTO, @PageableDefault(
            page = 0, size = 10, sort = "id",
            direction = Sort.Direction.ASC
    ) Pageable pageable) {

        Page<ContractsResponseDTO> contractsResponseDTOS = contractsService.findActiveContractsDynamic(contractsSearchRequestDTO, pageable);
        return ResponseEntity.ok().body(contractsResponseDTOS);
    }

    @GetMapping("/api/users/contracts/inactive")
    public ResponseEntity<Page<ContractsResponseDTO>> getInactiveContractsDynamic(ContractsSearchRequestDTO contractsSearchRequestDTO, @PageableDefault(
            page = 0, size = 10, sort = "id",
            direction = Sort.Direction.ASC
    ) Pageable pageable) {
        Page<ContractsResponseDTO> contractsResponseDTOS = contractsService.findInactiveContractsDynamic(contractsSearchRequestDTO, pageable);
        return ResponseEntity.ok().body(contractsResponseDTOS);
    }

    @GetMapping("/api/users/liquidated-contracts")
    public ResponseEntity<Page<ContractsResponseDTO>> getLiquidatedContracts(@PageableDefault(
            page = 0, size = 10, sort = "id",
            direction = Sort.Direction.ASC
    ) Pageable pageable) {
        Page<ContractsResponseDTO> contractsResponseDTOS = contractsService.findLiquidatedContract(pageable);
        return ResponseEntity.ok().body(contractsResponseDTOS);
    }

    @GetMapping("/api/users/contracts/{id}")
    public ResponseEntity<ContractsResponseDTO> getAContract(@PathVariable(value = "id") Integer id) {
        ContractsResponseDTO contractsResponseDTO = contractsService.findAContract(id);
        return ResponseEntity.status(HttpStatus.OK).body(contractsResponseDTO);
    }

    @PostMapping("/api/users/contracts")
    public ResponseEntity<ContractsResponseDTO> createAContract(@Valid @RequestBody ContractsCreateRequestDTO contractsCreateRequestDTO) {
        ContractsResponseDTO contractsResponseDTO = contractsService.createAContract(contractsCreateRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(contractsResponseDTO);
    }

    @PutMapping("/api/users/contracts/{id}")
    public ResponseEntity<ContractsResponseDTO> updateAContract(@Valid @RequestBody ContractsUpdateRequestDTO contractsUpdateRequestDTO, @PathVariable(value = "id") Integer id) {
        ContractsResponseDTO contractsResponseDTO = contractsService.updateAContract(id, contractsUpdateRequestDTO);
        return ResponseEntity.ok().body(contractsResponseDTO);
    }

    @PatchMapping("/api/users/contracts/{id}/liquidate")
    public ResponseEntity<ContractsResponseDTO> liquidateAContract(@PathVariable(value = "id") Integer id, @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime ngayThanhLy) {
        ContractsResponseDTO contractsResponseDTO = contractsService.liquidateAContract(id, ngayThanhLy);
        return ResponseEntity.ok().body(contractsResponseDTO);
    }

    @DeleteMapping("/api/users/contracts/{id}")
    public ResponseEntity<ContractsResponseDTO> deleteAContract(@PathVariable(value = "id") Integer id) {
        contractsService.deleteAContract(id);
        return ResponseEntity.noContent().build();
    }
}
