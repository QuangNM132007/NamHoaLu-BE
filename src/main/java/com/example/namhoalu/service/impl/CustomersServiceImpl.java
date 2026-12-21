package com.example.namhoalu.service.impl;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import com.example.namhoalu.globalexception.CustomsException.BadRequestException;
import com.example.namhoalu.globalexception.CustomsException.DuplicateResourceException;
import com.example.namhoalu.globalexception.CustomsException.ResourceNotFoundException;
import com.example.namhoalu.repositories.CustomersRepository;
import com.example.namhoalu.repositories.entity.CustomersEntity;
import com.example.namhoalu.service.CustomersService;
import com.example.namhoalu.service.model.customers.CustomersCreateRequestDTO;
import com.example.namhoalu.service.model.customers.CustomersResponseDTO;
import com.example.namhoalu.service.model.customers.CustomersSearchRequestDTO;
import com.example.namhoalu.service.model.customers.CustomersUpdateRequestDTO;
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
    public Page<CustomersResponseDTO> getActiveCustomersDynamic(CustomersSearchRequestDTO customersSearchRequestDTO, Pageable pageable) {
        customersSearchRequestDTO.setStatus(ActiveInactiveStatus.ACTIVE);
        Page<CustomersEntity> page = customersRepository.getCustomersDynamic(customersSearchRequestDTO, pageable);

        List<CustomersResponseDTO> customersResponseDTOList = new ArrayList<>();
        for (CustomersEntity item : page.getContent()) {
            customersResponseDTOList.add(fromCustomersEntityToCustomersResponseDTO(item));
        }
        return new PageImpl<>(customersResponseDTOList, pageable, page.getTotalElements());
    }

    @Override
    public Page<CustomersResponseDTO> getInactiveCustomersDynamic(CustomersSearchRequestDTO customersSearchRequestDTO, Pageable pageable) {
        customersSearchRequestDTO.setStatus(ActiveInactiveStatus.INACTIVE);
        Page<CustomersEntity> page = customersRepository.getCustomersDynamic(customersSearchRequestDTO, pageable);

        List<CustomersResponseDTO> customersResponseDTOList = new ArrayList<>();
        for (CustomersEntity item : page.getContent()) {
            customersResponseDTOList.add(fromCustomersEntityToCustomersResponseDTO(item));
        }
        return new PageImpl<>(customersResponseDTOList, pageable, page.getTotalElements());
    }

    @Override
    public CustomersResponseDTO createANewCustomer(CustomersCreateRequestDTO customersCreateRequestDTO) {
        String maKh = customersCreateRequestDTO.getMaKh().trim();

        if (customersRepository.existsById(maKh)) {
            throw new DuplicateResourceException("Mã khách hàng '" + maKh + "' đã tồn tại");
        }

        CustomersEntity customersEntity = CustomersEntity.builder()
                .maKh(maKh)
                .tenKh(customersCreateRequestDTO.getTenKh().trim())
                .diaChi(StringUtils.hasText(customersCreateRequestDTO.getDiaChi()) ? customersCreateRequestDTO.getDiaChi().trim() : "")
                .mst(StringUtils.hasText(customersCreateRequestDTO.getMst()) ? customersCreateRequestDTO.getMst().trim() : "")
                .dienThoai(StringUtils.hasText(customersCreateRequestDTO.getDienThoai()) ? customersCreateRequestDTO.getDienThoai().trim() : "")
                .daiDien(StringUtils.hasText(customersCreateRequestDTO.getDaiDien()) ? customersCreateRequestDTO.getDaiDien().trim() : "")
                .cccd(StringUtils.hasText(customersCreateRequestDTO.getCccd()) ? customersCreateRequestDTO.getCccd().trim() : "")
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
                .status(customersEntity.getStatus())
                .build();
    }

    @Override
    public CustomersResponseDTO updateACustomer(String maKh, CustomersUpdateRequestDTO customersUpdateRequestDTO) {
        String trimmedMaKh = maKh.trim();
        // 1. Lấy bản ghi gốc từ DB (đã chứa sẵn maKh và createdDate)
        CustomersEntity existingCustomerEntity = customersRepository.findById(trimmedMaKh)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy khách hàng " + trimmedMaKh));

        // 2. Chỉ cập nhật các thông tin thay đổi trên chính object cũ (KHÔNG dùng builder() tạo mới)
        existingCustomerEntity.setTenKh(customersUpdateRequestDTO.getTenKh().trim());
        existingCustomerEntity.setDiaChi(StringUtils.hasText(customersUpdateRequestDTO.getDiaChi()) ? customersUpdateRequestDTO.getDiaChi().trim() : "");
        existingCustomerEntity.setMst(StringUtils.hasText(customersUpdateRequestDTO.getMst()) ? customersUpdateRequestDTO.getMst().trim() : "");
        existingCustomerEntity.setDienThoai(StringUtils.hasText(customersUpdateRequestDTO.getDienThoai()) ? customersUpdateRequestDTO.getDienThoai().trim() : "");
        existingCustomerEntity.setDaiDien(StringUtils.hasText(customersUpdateRequestDTO.getDaiDien()) ? customersUpdateRequestDTO.getDaiDien().trim() : "");
        existingCustomerEntity.setCccd(StringUtils.hasText(customersUpdateRequestDTO.getCccd()) ? customersUpdateRequestDTO.getCccd().trim() : "");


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
        customersEntity.setStatus(ActiveInactiveStatus.INACTIVE);
        customersRepository.save(customersEntity);
    }

    @Override
    public CustomersResponseDTO getACustomerDetail(String maKh) {
        String trimmedMaKh = maKh.trim();
        CustomersEntity customersEntity = customersRepository.findById(trimmedMaKh)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy khách hàng " + trimmedMaKh));
        if (customersEntity.getStatus() == ActiveInactiveStatus.INACTIVE) {
            throw new BadRequestException("Khách hàng vừa tìm đã bị xóa hoặc không còn hoạt động");
        }

        return fromCustomersEntityToCustomersResponseDTO(customersEntity);
    }
}
