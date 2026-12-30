package com.example.namhoalu.service;

import com.example.namhoalu.service.model.business_types.BusinessTypesCreateRequestDTO;
import com.example.namhoalu.service.model.business_types.BusinessTypesResponseDTO;
import com.example.namhoalu.service.model.business_types.BusinessTypesSearchRequestDTO;
import com.example.namhoalu.service.model.business_types.BusinessTypesUpdateRequestDTO;

import java.util.List;

public interface BusinessTypesService {
    List<BusinessTypesResponseDTO> findActiveBusinessTypesDynamic(BusinessTypesSearchRequestDTO businessTypesSearchRequestDTO);

    List<BusinessTypesResponseDTO> findInactiveBusinessTypesDynamic(BusinessTypesSearchRequestDTO businessTypesSearchRequestDTO);

    BusinessTypesResponseDTO createABusinessTypes(BusinessTypesCreateRequestDTO businessTypesCreateRequestDTO);

    BusinessTypesResponseDTO reactivateABusinessType(String maNghiepVu);

    BusinessTypesResponseDTO getABusinessType(String maNghiepVu);

    BusinessTypesResponseDTO updateABusinessType(String maNghiepVu, BusinessTypesUpdateRequestDTO businessTypesUpdateRequestDTO);

    void deleteABusinessType(String maNghiepVu);
}
