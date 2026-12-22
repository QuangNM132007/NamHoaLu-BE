package com.example.namhoalu.service.impl;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import com.example.namhoalu.globalexception.CustomsException.DuplicateResourceException;
import com.example.namhoalu.globalexception.CustomsException.ResourceNotFoundException;
import com.example.namhoalu.repositories.BusinessTypesRepository;
import com.example.namhoalu.repositories.entity.BusinessTypesEntity;
import com.example.namhoalu.service.BusinessTypesService;
import com.example.namhoalu.service.model.business_types.BusinessTypesCreateRequestDTO;
import com.example.namhoalu.service.model.business_types.BusinessTypesResponseDTO;
import com.example.namhoalu.service.model.business_types.BusinessTypesSearchRequestDTO;
import com.example.namhoalu.service.model.business_types.BusinessTypesUpdateRequestDTO;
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

    @Override
    public List<BusinessTypesResponseDTO> findInactiveBusinessTypesDynamic(BusinessTypesSearchRequestDTO businessTypesSearchRequestDTO) {
        businessTypesSearchRequestDTO.setActiveInactiveStatus(ActiveInactiveStatus.INACTIVE);
        List<BusinessTypesEntity> businessTypesEntities = businessTypesRepository.getBusinessTypesDynamic(businessTypesSearchRequestDTO);
        return businessTypesEntities.stream().map(this::fromBusinessTypesEntityToResponseDTO).toList();
    }

    @Override
    public BusinessTypesResponseDTO createABusinessTypes(BusinessTypesCreateRequestDTO businessTypesCreateRequestDTO) {

        if (businessTypesRepository.findByMaNghiepVuAndStatus(businessTypesCreateRequestDTO.getMaNghiepVu(), ActiveInactiveStatus.ACTIVE).isPresent()) {
            throw new DuplicateResourceException("Mã nghiệp vụ đã tồn tại");
        }
        if (businessTypesRepository.findByMaNghiepVuAndStatus(businessTypesCreateRequestDTO.getMaNghiepVu(), ActiveInactiveStatus.INACTIVE).isPresent()) {
            throw new DuplicateResourceException("Mã nghiệp vụ đã từng tồn tại và đang bị ngừng hoạt động. Có thể vào danh sách ngừng hoạt động và kích hoạt lại");
        }

        BusinessTypesEntity businessTypesEntity = BusinessTypesEntity.builder().maNghiepVu(businessTypesCreateRequestDTO.getMaNghiepVu()).tenNghiepVu(businessTypesCreateRequestDTO.getTenNghiepVu()).build();

        BusinessTypesEntity saved = businessTypesRepository.save(businessTypesEntity);
        return fromBusinessTypesEntityToResponseDTO(saved);
    }

    @Override
    public BusinessTypesResponseDTO reactivateABusinessType(String maNghiepVu) {
        BusinessTypesEntity businessTypesEntity = businessTypesRepository.findByMaNghiepVuAndStatus(maNghiepVu, ActiveInactiveStatus.INACTIVE).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy nghiệp vụ với mã nghiệp vụ là " + maNghiepVu));

        businessTypesEntity.setStatus(ActiveInactiveStatus.INACTIVE);
        BusinessTypesEntity saved = businessTypesRepository.save(businessTypesEntity);
        return fromBusinessTypesEntityToResponseDTO(saved);
    }

    @Override
    public BusinessTypesResponseDTO getABusinessType(String maNghiepVu) {
        BusinessTypesEntity businessTypesEntity = businessTypesRepository.findByMaNghiepVuAndStatus(maNghiepVu, ActiveInactiveStatus.ACTIVE).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy nghiệp vụ với mã nghiệp vụ là " + maNghiepVu));

        return fromBusinessTypesEntityToResponseDTO(businessTypesEntity);
    }

    @Override
    public BusinessTypesResponseDTO updateABusinessType(String maNghiepVu, BusinessTypesUpdateRequestDTO businessTypesUpdateRequestDTO) {
        BusinessTypesEntity businessTypesEntity = businessTypesRepository.findByMaNghiepVuAndStatus(maNghiepVu, ActiveInactiveStatus.ACTIVE).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy nghiệp vụ với mã nghiệp vụ là " + maNghiepVu));

        businessTypesEntity.setTenNghiepVu(businessTypesUpdateRequestDTO.getTenNghiepVu().trim());
        BusinessTypesEntity saved = businessTypesRepository.save(businessTypesEntity);
        return fromBusinessTypesEntityToResponseDTO(saved);
    }

    @Override
    public void deleteABusinessType(String maNghiepVu) {
        BusinessTypesEntity businessTypesEntity = businessTypesRepository.findByMaNghiepVuAndStatus(maNghiepVu, ActiveInactiveStatus.ACTIVE).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy nghiệp vụ với mã nghiệp vụ là " + maNghiepVu));

        businessTypesEntity.setStatus(ActiveInactiveStatus.INACTIVE);
        
    }
}
