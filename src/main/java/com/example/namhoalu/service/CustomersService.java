package com.example.namhoalu.service;


import com.example.namhoalu.service.model.CustomersRequestDTO;
import com.example.namhoalu.service.model.CustomersResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CustomersService {


    Page<CustomersResponseDTO> getCustomersDynamic(CustomersRequestDTO customersRequestDTO, Pageable pageable);

    CustomersResponseDTO createANewCustomer(CustomersRequestDTO customersRequestDTO);

    CustomersResponseDTO updateACustomer(String maKh, CustomersRequestDTO customersRequestDTO);

    void deleteACustomer(String maKh);

    CustomersResponseDTO getACustomerDetail(String maKh);

}
