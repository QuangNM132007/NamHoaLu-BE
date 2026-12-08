package com.example.namhoalu.service.impl;

import com.example.namhoalu.globalexception.CustomsException.DuplicateResourceException;
import com.example.namhoalu.globalexception.CustomsException.ResourceNotFoundException;
import com.example.namhoalu.repositories.CustomersRepository;
import com.example.namhoalu.repositories.entity.CustomersEntity;
import com.example.namhoalu.service.CustomersService;
import com.example.namhoalu.service.model.Customers.CustomersRequestDTO;
import com.example.namhoalu.service.model.Customers.CustomersResponseDTO;
import com.example.namhoalu.service.model.Customers.CustomersSearchRequestDTO;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class CustomersServiceImpl implements CustomersService {
    @Autowired
    private CustomersRepository customersRepository;

    @Override
    public Page<CustomersResponseDTO> getCustomersDynamic(CustomersSearchRequestDTO customersSearchRequestDTO, Pageable pageable) {
        Page<CustomersEntity> page = customersRepository.getCustomersDynamic(customersSearchRequestDTO, pageable);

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

        CustomersEntity customersEntity = CustomersEntity.builder()
                .maKh(maKh)
                .tenKh(customersRequestDTO.getTenKh().trim())
                .diaChi(StringUtils.hasText(customersRequestDTO.getDiaChi()) ? customersRequestDTO.getDiaChi().trim() : "")
                .mst(StringUtils.hasText(customersRequestDTO.getMst()) ? customersRequestDTO.getMst().trim() : "")
                .dienThoai(StringUtils.hasText(customersRequestDTO.getDienThoai()) ? customersRequestDTO.getDienThoai().trim() : "")
                .daiDien(StringUtils.hasText(customersRequestDTO.getDaiDien()) ? customersRequestDTO.getDaiDien().trim() : "")
                .cccd(StringUtils.hasText(customersRequestDTO.getCccd()) ? customersRequestDTO.getCccd().trim() : "")
                .build();

        CustomersEntity savedEntity = customersRepository.save(customersEntity);
        return fromCustomersEntityToCustomersResponseDTO(savedEntity);
    }

    private CustomersResponseDTO fromCustomersEntityToCustomersResponseDTO(CustomersEntity customersEntity) {
        return CustomersResponseDTO.builder()
                .maKh(customersEntity.getMaKh() != null ? customersEntity.getMaKh().trim() : null)
                .tenKh(customersEntity.getTenKh() != null ? customersEntity.getTenKh().trim() : null)
                .diaChi(customersEntity.getDiaChi() != null ? customersEntity.getDiaChi().trim() : null)
                .mst(customersEntity.getMst() != null ? customersEntity.getMst().trim() : null)
                .dienThoai(customersEntity.getDienThoai() != null ? customersEntity.getDienThoai().trim() : null)
                .daiDien(customersEntity.getDaiDien() != null ? customersEntity.getDaiDien().trim() : null)
                .cccd(customersEntity.getCccd() != null ? customersEntity.getCccd().trim() : null)
                .createdDate(customersEntity.getCreatedDate())
                .build();
    }

    @Override
    public CustomersResponseDTO updateACustomer(String maKh, CustomersRequestDTO customersRequestDTO) {
        String trimmedMaKh = maKh.trim();
        // 1. Lấy bản ghi gốc từ DB (đã chứa sẵn maKh và createdDate)
        CustomersEntity existingCustomerEntity = customersRepository.findById(trimmedMaKh)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy khách hàng " + trimmedMaKh));

        // 2. Chỉ cập nhật các thông tin thay đổi trên chính object cũ (KHÔNG dùng builder() tạo mới)
        existingCustomerEntity.setTenKh(customersRequestDTO.getTenKh().trim());
        existingCustomerEntity.setDiaChi(StringUtils.hasText(customersRequestDTO.getDiaChi()) ? customersRequestDTO.getDiaChi().trim() : "");
        existingCustomerEntity.setMst(StringUtils.hasText(customersRequestDTO.getMst()) ? customersRequestDTO.getMst().trim() : "");
        existingCustomerEntity.setDienThoai(StringUtils.hasText(customersRequestDTO.getDienThoai()) ? customersRequestDTO.getDienThoai().trim() : "");
        existingCustomerEntity.setDaiDien(StringUtils.hasText(customersRequestDTO.getDaiDien()) ? customersRequestDTO.getDaiDien().trim() : "");
        existingCustomerEntity.setCccd(StringUtils.hasText(customersRequestDTO.getCccd()) ? customersRequestDTO.getCccd().trim() : "");

        // Không đụng vào maKh

        // 3. Lưu lại và trả về DTO
        CustomersEntity updatedEntity = customersRepository.save(existingCustomerEntity);
        return fromCustomersEntityToCustomersResponseDTO(updatedEntity);
    }

    @Override
    public void deleteACustomer(String maKh) {
        String trimmedMaKh = maKh.trim();
        CustomersEntity customersEntity = customersRepository.findById(trimmedMaKh)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy khách hàng " + trimmedMaKh));
        customersRepository.deleteById(trimmedMaKh);
    }

    @Override
    public CustomersResponseDTO getACustomerDetail(String maKh) {
        String trimmedMaKh = maKh.trim();
        CustomersEntity customersEntity = customersRepository.findById(trimmedMaKh)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy khách hàng " + trimmedMaKh));

        return fromCustomersEntityToCustomersResponseDTO(customersEntity);
    }
}
