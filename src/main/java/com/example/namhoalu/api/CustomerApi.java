package com.example.namhoalu.api;

import com.example.namhoalu.service.CustomersService;
import com.example.namhoalu.service.model.CustomersRequestDTO;
import com.example.namhoalu.service.model.CustomersResponseDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class CustomerApi {
    @Autowired
    private CustomersService customersService;

    @GetMapping("/api/customers")
    public ResponseEntity<List<CustomersResponseDTO>> findCustomersDynamic(CustomersRequestDTO customersRequestDTO) {
        List<CustomersResponseDTO> customersResponseDTOList = customersService.findCustomersDynamic(customersRequestDTO);
        return ResponseEntity.status(HttpStatus.OK).body(customersResponseDTOList);
    }

    // @RequestBody dùng để lấy json từ fe truyền xuống. không dùng param trên url.
    @PostMapping("/api/customers")
    public ResponseEntity<CustomersResponseDTO> createANewCustomer(@Valid @RequestBody CustomersRequestDTO customersRequestDTO) {
        CustomersResponseDTO customersResponseDTO = customersService.createANewCustomer(customersRequestDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(customersResponseDTO);
    }

}
