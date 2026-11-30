package com.example.namhoalu.service.impl;

import com.example.namhoalu.globalexception.CustomsException.DuplicateResourceException;
import com.example.namhoalu.globalexception.CustomsException.ResourceNotFoundException;
import com.example.namhoalu.repositories.CustomersRepository;
import com.example.namhoalu.repositories.entity.CustomersEntity;
import com.example.namhoalu.service.CustomersService;
import com.example.namhoalu.service.model.CustomersRequestDTO;
import com.example.namhoalu.service.model.CustomersResponseDTO;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class CustomersServiceImpl implements CustomersService {
    @Autowired
    private CustomersRepository customersRepository;

    @Override
    public Page<CustomersResponseDTO> getCustomersDynamic(CustomersRequestDTO customersRequestDTO, Pageable pageable) {
        Page<CustomersEntity> page = customersRepository.getCustomersDynamic(customersRequestDTO, pageable);

        List<CustomersResponseDTO> customersResponseDTOList = new ArrayList<>();
        for (CustomersEntity item : page.getContent()) {
            customersResponseDTOList.add(fromCustomersEntityToCustomersResponseDTO(item));
        }
        return new PageImpl<>(customersResponseDTOList, pageable, page.getTotalElements());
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

    @Override
    public CustomersResponseDTO updateACustomer(String maKh, CustomersRequestDTO customersRequestDTO) {
        // 1. Lấy bản ghi gốc từ DB (đã chứa sẵn maKh và createdDate)
        CustomersEntity existingCustomerEntity = customersRepository.findById(maKh.trim())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy khách hàng " + maKh));

        // 2. Chỉ cập nhật các thông tin thay đổi trên chính object cũ (KHÔNG dùng builder() tạo mới)
        existingCustomerEntity.setMaKh(customersRequestDTO.getMaKh() != null ? customersRequestDTO.getMaKh() : null);
        existingCustomerEntity.setTenKh(customersRequestDTO.getTenKh() != null ? customersRequestDTO.getTenKh().trim() : null);
        existingCustomerEntity.setDiaChi(customersRequestDTO.getDiaChi() != null ? customersRequestDTO.getDiaChi().trim() : null);
        existingCustomerEntity.setMst(customersRequestDTO.getMst() != null ? customersRequestDTO.getMst().trim() : null);
        existingCustomerEntity.setDienThoai(customersRequestDTO.getDienThoai() != null ? customersRequestDTO.getDienThoai().trim() : null);
        existingCustomerEntity.setDaiDien(customersRequestDTO.getDaiDien() != null ? customersRequestDTO.getDaiDien().trim() : null);
        existingCustomerEntity.setCccd(customersRequestDTO.getCccd() != null ? customersRequestDTO.getCccd().trim() : null);
        existingCustomerEntity.setCreatedDate(customersRequestDTO.getCreatedDate() != null ? customersRequestDTO.getCreatedDate() : null);
        // Không đụng vào maKh

        // 3. Lưu lại và trả về DTO
        CustomersEntity updatedEntity = customersRepository.save(existingCustomerEntity);
        return fromCustomersEntityToCustomersResponseDTO(updatedEntity);
    }

    @Override
    public void deleteACustomer(String maKh) {
        CustomersEntity customersEntity = customersRepository.findById(maKh).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy khách hàng " + maKh));
        customersRepository.deleteById(maKh);

    }

    @Override
    public CustomersResponseDTO getACustomerDetail(String maKh) {
        CustomersEntity customersEntity = customersRepository.findById(maKh).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy khách hàng " + maKh));

        return fromCustomersEntityToCustomersResponseDTO(customersEntity);
    }
}