package com.example.namhoalu.service.impl;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import com.example.namhoalu.repositories.BusinessTypesRepository;
import com.example.namhoalu.repositories.entity.BusinessTypesEntity;
import com.example.namhoalu.service.BusinessTypesService;
import com.example.namhoalu.service.model.business_types.BusinessTypesResponseDTO;
import com.example.namhoalu.service.model.business_types.BusinessTypesSearchRequestDTO;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class BusinessTypesServiceImpl implements BusinessTypesService {
    @Autowired
    private BusinessTypesRepository businessTypesRepository;

    private BusinessTypesResponseDTO fromBusinessTypesEntityToResponseDTO(BusinessTypesEntity businessTypesEntity) {
        return BusinessTypesResponseDTO.builder().maNghiepVu(businessTypesEntity.getMaNghiepVu()).tenNghiepVu(businessTypesEntity.getTenNghiepVu()).activeInactiveStatus(businessTypesEntity.getStatus()).build();
    }

    @Override
    public List<BusinessTypesResponseDTO> findActiveBusinessTypesDynamic(BusinessTypesSearchRequestDTO businessTypesSearchRequestDTO) {
        businessTypesSearchRequestDTO.setActiveInactiveStatus(ActiveInactiveStatus.ACTIVE);
        List<BusinessTypesEntity> businessTypesEntities = businessTypesRepository.getBusinessTypesDynamic(businessTypesSearchRequestDTO);
        return businessTypesEntities.stream().map(this::fromBusinessTypesEntityToResponseDTO).toList();
    }

    public List<BusinessTypesResponseDTO> findInactiveBusinessTypesDynamic(BusinessTypesSearchRequestDTO businessTypesSearchRequestDTO) {
        businessTypesSearchRequestDTO.setActiveInactiveStatus(ActiveInactiveStatus.INACTIVE);
        List<BusinessTypesEntity> businessTypesEntities = businessTypesRepository.getBusinessTypesDynamic(businessTypesSearchRequestDTO);
        return businessTypesEntities.stream().map(this::fromBusinessTypesEntityToResponseDTO).toList();
    }
}
