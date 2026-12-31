package com.example.namhoalu.repositories.customs.customsimpl;

import com.example.namhoalu.repositories.customs.WarehouseSlipsRepositoryCustom;
import com.example.namhoalu.repositories.entity.WarehouseSlipsEntity;
import com.example.namhoalu.service.model.warehouse_slips.WarehouseSlipsSearchRequestDTO;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class WarehouseSlipsRepositoryCustomImpl implements WarehouseSlipsRepositoryCustom {

    @PersistenceContext
    private EntityManager em;

    @Override

    public Page<WarehouseSlipsEntity> findWarehouseSlipsDynamic(WarehouseSlipsSearchRequestDTO searchRequestDTO, Pageable pageable) {
        StringBuilder where = new StringBuilder(" WHERE 1=1");
        Map<String, Object> params = new HashMap<>();

        if (StringUtils.hasText(searchRequestDTO.getLoai())) {
            where.append(" AND NHAPXUAT.Loai = :loai");
            params.put("loai", searchRequestDTO.getLoai().trim().toUpperCase());
        }
        if (StringUtils.hasText(searchRequestDTO.getMaKh())) {
            where.append(" AND NHAPXUAT.MaKH LIKE :maKh");
            params.put("maKh", "%" + searchRequestDTO.getMaKh().trim() + "%");
        }
        if (StringUtils.hasText(searchRequestDTO.getMaKhThue())) {
            where.append(" AND NHAPXUAT.MaKHThue LIKE :maKhThue");
            params.put("maKhThue", "%" + searchRequestDTO.getMaKhThue().trim() + "%");
        }
        if (searchRequestDTO.getTuNgay() != null) {
            where.append(" AND NHAPXUAT.Ngay >= :tuNgay");
            params.put("tuNgay", searchRequestDTO.getTuNgay());
        }
        if (searchRequestDTO.getDenNgay() != null) {
            where.append(" AND NHAPXUAT.Ngay <= :denNgay");
            params.put("denNgay", searchRequestDTO.getDenNgay());
        }
        if (searchRequestDTO.getStatus() != null) {
            where.append(" AND NHAPXUAT.Status = :status");
            params.put("status", searchRequestDTO.getStatus().name());
        }

        String countSql = "SELECT COUNT(*) FROM NHAPXUAT" + where;
        Query countQuery = em.createNativeQuery(countSql);
        params.forEach(countQuery::setParameter);
        long totalElements = ((Number) countQuery.getSingleResult()).longValue();

        String dataSql = "SELECT NHAPXUAT.* FROM NHAPXUAT"
                + where
                + " ORDER BY NHAPXUAT.Ngay DESC, NHAPXUAT.Id DESC"
                + " OFFSET " + pageable.getOffset()
                + " ROWS FETCH NEXT " + pageable.getPageSize()
                + " ROWS ONLY";

        Query dataQuery = em.createNativeQuery(dataSql, WarehouseSlipsEntity.class);
        params.forEach(dataQuery::setParameter);
        List<WarehouseSlipsEntity> resultList = dataQuery.getResultList();

        return new PageImpl<>(resultList, pageable, totalElements);
    }
}
