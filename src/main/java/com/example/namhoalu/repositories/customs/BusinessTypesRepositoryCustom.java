package com.example.namhoalu.repositories.customs;

import com.example.namhoalu.repositories.entity.BusinessTypesEntity;
import com.example.namhoalu.service.model.business_types.BusinessTypesSearchRequestDTO;

import java.util.List;

public interface BusinessTypesRepositoryCustom {
    List<BusinessTypesEntity> getBusinessTypesDynamic(BusinessTypesSearchRequestDTO businessTypesSearchRequestDTO);
}
