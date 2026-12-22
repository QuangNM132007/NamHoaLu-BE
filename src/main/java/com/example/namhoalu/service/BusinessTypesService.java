package com.example.namhoalu.service;

import com.example.namhoalu.service.model.business_types.BusinessTypesResponseDTO;
import com.example.namhoalu.service.model.business_types.BusinessTypesSearchRequestDTO;

import java.util.List;

public interface BusinessTypesService {
    List<BusinessTypesResponseDTO> findBusinessTypesDynamic(BusinessTypesSearchRequestDTO businessTypesSearchRequestDTO);
}
