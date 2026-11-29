package com.example.namhoalu.service.impl;

import com.example.namhoalu.repositories.CustomersRepository;
import com.example.namhoalu.repositories.entity.CustomersEntity;
import com.example.namhoalu.service.CustomersService;
import com.example.namhoalu.service.model.CustomersRequestDTO;
import com.example.namhoalu.service.model.CustomersResponseDTO;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class CustomersServiceImpl implements CustomersService {
    @Autowired
    private CustomersRepository customersRepository;
    

    public List<CustomersResponseDTO> findCustomersDynamic(CustomersRequestDTO customersRequestDTO) {
        List<CustomersEntity> customersEntities = customersRepository.findCustomersDynamic(customersRequestDTO);

        List<CustomersResponseDTO> customersResponseDTOList = new ArrayList<>();
        for (CustomersEntity item : customersEntities) {
            CustomersResponseDTO customersResponseDTO = CustomersResponseDTO.builder().maKh(item.getMaKh()).tenKh(item.getTenKh()).diaChi(item.getDiaChi()).mst(item.getMst()).dienThoai(item.getDienThoai()).daiDien(item.getDaiDien()).cccd(item.getCccd()).createdDate(item.getCreatedDate()).build();

            customersResponseDTOList.add(customersResponseDTO);
        }
        return customersResponseDTOList;
    }
}
