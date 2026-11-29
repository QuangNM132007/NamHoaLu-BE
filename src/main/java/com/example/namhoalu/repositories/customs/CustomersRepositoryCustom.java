package com.example.namhoalu.repositories.customs;

import com.example.namhoalu.repositories.entity.CustomersEntity;
import com.example.namhoalu.service.model.CustomersRequestDTO;

import java.util.List;

public interface CustomersRepositoryCustom {
    List<CustomersEntity> findCustomersDynamic(CustomersRequestDTO customersRequestDTO);
}
