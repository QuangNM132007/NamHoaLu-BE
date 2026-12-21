package com.example.namhoalu.api.users;

import com.example.namhoalu.service.ContractsService;
import com.example.namhoalu.service.model.contracts.ContractsResponseDTO;
import com.example.namhoalu.service.model.contracts.ContractsSearchRequestDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ContractsApi {

    @Autowired
    private ContractsService contractsService;

    @GetMapping("/api/users/contracts")
    public ResponseEntity<List<ContractsResponseDTO>> getContractsDynamic(ContractsSearchRequestDTO contractsSearchRequestDTO) {
        List<ContractsResponseDTO> contractsResponseDTOS = contractsService.findContractsDynamic(contractsSearchRequestDTO);
        return ResponseEntity.ok().body(contractsResponseDTOS);
    }
}
