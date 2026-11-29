package com.example.namhoalu.service.impl;

import com.example.namhoalu.globalexception.CustomsException.DuplicateResourceException;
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

    @Override
    public List<CustomersResponseDTO> findCustomersDynamic(CustomersRequestDTO customersRequestDTO) {
        List<CustomersEntity> customersEntities = customersRepository.findCustomersDynamic(customersRequestDTO);

        List<CustomersResponseDTO> customersResponseDTOList = new ArrayList<>();
        for (CustomersEntity item : customersEntities) {
            CustomersResponseDTO customersResponseDTO = CustomersResponseDTO.builder().maKh(item.getMaKh()).tenKh(item.getTenKh()).diaChi(item.getDiaChi()).mst(item.getMst()).dienThoai(item.getDienThoai()).daiDien(item.getDaiDien()).cccd(item.getCccd()).createdDate(item.getCreatedDate()).build();

            customersResponseDTOList.add(customersResponseDTO);
        }
        return customersResponseDTOList;
    }

    @Override
    public CustomersResponseDTO createANewCustomer(CustomersRequestDTO customersRequestDTO) {
        String maKh = customersRequestDTO.getMaKh().trim();

        if (customersRepository.existsById(maKh)) {
            throw new DuplicateResourceException("Mã khách hàng '" + maKh + "' đã tồn tại");
        }

        CustomersEntity customersEntity = CustomersEntity.builder().maKh(customersRequestDTO.getMaKh().trim()).tenKh(customersRequestDTO.getTenKh()).diaChi(customersRequestDTO.getDiaChi()).mst(customersRequestDTO.getMst().trim()).dienThoai(customersRequestDTO.getDienThoai().trim()).daiDien(customersRequestDTO.getDaiDien()).cccd(customersRequestDTO.getCccd().trim()).createdDate(customersRequestDTO.getCreatedDate()).build();

        CustomersResponseDTO customersResponseDTO = fromCustomersEntityToCustomersResponseDTO(customersEntity);

        customersRepository.save(customersEntity);
        return customersResponseDTO;
    }

    private CustomersResponseDTO fromCustomersEntityToCustomersResponseDTO(CustomersEntity customersEntity) {
        CustomersResponseDTO customersResponseDTO = CustomersResponseDTO.builder().maKh(customersEntity.getMaKh().trim()).tenKh(customersEntity.getTenKh()).diaChi(customersEntity.getDiaChi()).mst(customersEntity.getMst().trim()).dienThoai(customersEntity.getDienThoai().trim()).daiDien(customersEntity.getDaiDien()).cccd(customersEntity.getCccd().trim()).createdDate(customersEntity.getCreatedDate()).build();

        return customersResponseDTO;
    }
}
