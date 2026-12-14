package com.example.namhoalu.service;


import com.example.namhoalu.service.model.customers.CustomersRequestDTO;
import com.example.namhoalu.service.model.customers.CustomersResponseDTO;
import com.example.namhoalu.service.model.customers.CustomersSearchRequestDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CustomersService {


    Page<CustomersResponseDTO> getCustomersDynamic(CustomersSearchRequestDTO customersSearchRequestDTO, Pageable pageable);

    CustomersResponseDTO createANewCustomer(CustomersRequestDTO customersRequestDTO);

    CustomersResponseDTO updateACustomer(String maKh, CustomersRequestDTO customersRequestDTO);

    void deleteACustomer(String maKh);

    CustomersResponseDTO getACustomerDetail(String maKh);

}
