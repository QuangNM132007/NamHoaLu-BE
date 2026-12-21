package com.example.namhoalu.api.users;

import com.example.namhoalu.service.CustomersService;
import com.example.namhoalu.service.model.customers.CustomersCreateRequestDTO;
import com.example.namhoalu.service.model.customers.CustomersResponseDTO;
import com.example.namhoalu.service.model.customers.CustomersSearchRequestDTO;
import com.example.namhoalu.service.model.customers.CustomersUpdateRequestDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class CustomersApi {
    @Autowired
    private CustomersService customersService;

    @GetMapping("/api/users/customers")
    public ResponseEntity<Page<CustomersResponseDTO>> getCustomersDynamic(CustomersSearchRequestDTO customersSearchRequestDTO, @PageableDefault(page = 0, size = 10, sort = "maKh", direction = Sort.Direction.ASC) Pageable pageable) {

        Page<CustomersResponseDTO> customersResponseDTOPage = customersService.getActiveCustomersDynamic(customersSearchRequestDTO, pageable);

        return ResponseEntity.status(HttpStatus.OK).body(customersResponseDTOPage);
    }

    @GetMapping("/api/users/customers/inactive")
    public ResponseEntity<Page<CustomersResponseDTO>> getInactiveCustomersDynamic(CustomersSearchRequestDTO customersSearchRequestDTO, @PageableDefault(page = 0, size = 10, sort = "maKh", direction = Sort.Direction.ASC) Pageable pageable) {

        Page<CustomersResponseDTO> customersResponseDTOPage = customersService.getInactiveCustomersDynamic(customersSearchRequestDTO, pageable);

        return ResponseEntity.status(HttpStatus.OK).body(customersResponseDTOPage);
    }


    @GetMapping("/api/users/customers/{maKh}")
    public ResponseEntity<CustomersResponseDTO> getACustomerDetail(@PathVariable(name = "maKh") String maKh) {
        CustomersResponseDTO customersResponseDTO = customersService.getACustomerDetail(maKh);
        return ResponseEntity.status(HttpStatus.OK).body(customersResponseDTO);
    }

    // @RequestBody dùng để lấy json từ fe truyền xuống. không dùng param trên url.
    @PostMapping("/api/users/customers")
    public ResponseEntity<CustomersResponseDTO> createANewCustomer(@Valid @RequestBody CustomersCreateRequestDTO customersCreateRequestDTO) {
        CustomersResponseDTO customersResponseDTO = customersService.createANewCustomer(customersCreateRequestDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(customersResponseDTO);
    }

    @PutMapping("/api/users/customers/{maKh}")
    public ResponseEntity<CustomersResponseDTO> updateACustomer(@Valid @RequestBody CustomersUpdateRequestDTO customersUpdateRequestDTO, @PathVariable(name = "maKh") String maKh) {
        CustomersResponseDTO customersResponseDTO1 = customersService.updateACustomer(maKh, customersUpdateRequestDTO);
        return ResponseEntity.status(HttpStatus.OK).body(customersResponseDTO1);
    }

    @DeleteMapping("/api/users/customers/{maKh}")
    public ResponseEntity<CustomersResponseDTO> deleteACustomer(@PathVariable(name = "maKh") String maKh) {
        customersService.deleteACustomer(maKh);
        return ResponseEntity.noContent().build();
    }

}
