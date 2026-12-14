package com.example.namhoalu.repositories.customs;

import com.example.namhoalu.repositories.entity.CustomersEntity;
import com.example.namhoalu.service.model.customers.CustomersSearchRequestDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CustomersRepositoryCustom {
    Page<CustomersEntity> getCustomersDynamic(CustomersSearchRequestDTO customersSearchRequestDTO, Pageable pageable);
}
