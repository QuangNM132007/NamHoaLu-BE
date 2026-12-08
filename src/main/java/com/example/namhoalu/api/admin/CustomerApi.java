package com.example.namhoalu.api.admin;

import com.example.namhoalu.service.CustomersService;
import com.example.namhoalu.service.model.Customers.CustomersRequestDTO;
import com.example.namhoalu.service.model.Customers.CustomersResponseDTO;
import com.example.namhoalu.service.model.Customers.CustomersSearchRequestDTO;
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
public class CustomerApi {
    @Autowired
    private CustomersService customersService;

    @GetMapping("/api/admin/customers")
    public ResponseEntity<Page<CustomersResponseDTO>> getCustomersDynamic(CustomersSearchRequestDTO customersSearchRequestDTO, @PageableDefault(page = 0, size = 10, sort = "maKh", direction = Sort.Direction.ASC) Pageable pageable) {

        Page<CustomersResponseDTO> customersResponseDTOPage = customersService.getCustomersDynamic(customersSearchRequestDTO, pageable);

        return ResponseEntity.status(HttpStatus.OK).body(customersResponseDTOPage);
    }


    @GetMapping("/api/admin/customers/{maKh}")
    public ResponseEntity<CustomersResponseDTO> getACustomerDetail(@PathVariable(name = "maKh") String maKh) {
        CustomersResponseDTO customersResponseDTO = customersService.getACustomerDetail(maKh);
        return ResponseEntity.status(HttpStatus.OK).body(customersResponseDTO);
    }

    // @RequestBody dùng để lấy json từ fe truyền xuống. không dùng param trên url.
    @PostMapping("/api/admin/customers")
    public ResponseEntity<CustomersResponseDTO> createANewCustomer(@Valid @RequestBody CustomersRequestDTO customersRequestDTO) {
        CustomersResponseDTO customersResponseDTO = customersService.createANewCustomer(customersRequestDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(customersResponseDTO);
    }

    @PutMapping("/api/admin/customers/{maKh}")
    public ResponseEntity<CustomersResponseDTO> updateACustomer(@Valid @RequestBody CustomersRequestDTO customersRequestDTO, @PathVariable(name = "maKh") String maKh) {
        CustomersResponseDTO customersResponseDTO1 = customersService.updateACustomer(maKh, customersRequestDTO);
        return ResponseEntity.status(HttpStatus.OK).body(customersResponseDTO1);
    }

    @DeleteMapping("/api/admin/customers/{maKh}")
    public ResponseEntity<CustomersResponseDTO> deleteACustomer(@PathVariable(name = "maKh") String maKh) {
        customersService.deleteACustomer(maKh);
        return ResponseEntity.noContent().build();
    }

}
