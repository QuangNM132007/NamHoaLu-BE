package com.example.namhoalu.service;


import com.example.namhoalu.service.model.CustomersRequestDTO;
import com.example.namhoalu.service.model.CustomersResponseDTO;

import java.util.List;

public interface CustomersService {


    List<CustomersResponseDTO> getCustomersDynamic(CustomersRequestDTO customersRequestDTO);

    CustomersResponseDTO createANewCustomer(CustomersRequestDTO customersRequestDTO);

    CustomersResponseDTO updateACustomer(String maKh, CustomersRequestDTO customersRequestDTO);

    void deleteACustomer(String maKh);

    CustomersResponseDTO getACustomerDetail(String maKh);

}
