package com.example.namhoalu.service;


import com.example.namhoalu.service.model.customers.CustomersCreateRequestDTO;
import com.example.namhoalu.service.model.customers.CustomersResponseDTO;
import com.example.namhoalu.service.model.customers.CustomersSearchRequestDTO;
import com.example.namhoalu.service.model.customers.CustomersUpdateRequestDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CustomersService {


    Page<CustomersResponseDTO> getActiveCustomersDynamic(CustomersSearchRequestDTO customersSearchRequestDTO, Pageable pageable);

    Page<CustomersResponseDTO> getInactiveCustomersDynamic(CustomersSearchRequestDTO customersSearchRequestDTO, Pageable pageable);

    CustomersResponseDTO createANewCustomer(CustomersCreateRequestDTO customersCreateRequestDTO);

    CustomersResponseDTO updateACustomer(String maKh, CustomersUpdateRequestDTO customersUpdateRequestDTO);

    void deleteACustomer(String maKh);

    CustomersResponseDTO getACustomerDetail(String maKh);

}
