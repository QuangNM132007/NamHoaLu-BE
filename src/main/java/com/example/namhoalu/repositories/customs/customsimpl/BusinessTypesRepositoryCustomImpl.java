package com.example.namhoalu.repositories.customs.customsimpl;

import com.example.namhoalu.repositories.customs.BusinessTypesRepositoryCustom;
import com.example.namhoalu.repositories.entity.BusinessTypesEntity;
import com.example.namhoalu.service.model.business_types.BusinessTypesSearchRequestDTO;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

import java.util.List;

@Repository
public class BusinessTypesRepositoryCustomImpl implements BusinessTypesRepositoryCustom {
    @PersistenceContext
    private EntityManager em;

    @Override
    public List<BusinessTypesEntity> getBusinessTypesDynamic(BusinessTypesSearchRequestDTO businessTypesSearchRequestDTO) {
        StringBuilder sql = new StringBuilder("select NGHIEPVU.* from NGHIEPVU where 1=1");
        StringBuilder where = new StringBuilder();
        if (StringUtils.hasText(businessTypesSearchRequestDTO.getMaNghiepVu())) {
            where.append(" and MaNghiepVu like N'%" + businessTypesSearchRequestDTO.getMaNghiepVu() + "%'");
        }
        if (StringUtils.hasText(businessTypesSearchRequestDTO.getTenNghiepVu())) {
            where.append(" and TenNghiepVu like N'%" + businessTypesSearchRequestDTO.getTenNghiepVu() + "%'");
        }
        if (businessTypesSearchRequestDTO.getActiveInactiveStatus() != null) {
            where.append(" and Status = '" + businessTypesSearchRequestDTO.getActiveInactiveStatus().name() + "'");
        }
        sql.append(where);

        Query query = em.createNativeQuery(sql.toString(), BusinessTypesEntity.class);
        return query.getResultList();
    }
}
