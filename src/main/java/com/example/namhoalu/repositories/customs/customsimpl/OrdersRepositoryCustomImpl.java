package com.example.namhoalu.repositories.customs.customsimpl;

import com.example.namhoalu.repositories.customs.OrdersRepositoryCustom;
import com.example.namhoalu.repositories.entity.OrdersEntity;
import com.example.namhoalu.service.model.orders.OrdersSearchRequestDTO;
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
public class OrdersRepositoryCustomImpl implements OrdersRepositoryCustom {

    @PersistenceContext
    private EntityManager em;

    @Override
    @SuppressWarnings("unchecked")
    public Page<OrdersEntity> findOrdersDynamic(OrdersSearchRequestDTO searchRequestDTO, Pageable pageable) {
        StringBuilder where = new StringBuilder(" WHERE 1=1");
        Map<String, Object> params = new HashMap<>();

        if (StringUtils.hasText(searchRequestDTO.getMaKh())) {
            where.append(" AND DONHANG.MaKH LIKE :maKh");
            params.put("maKh", "%" + searchRequestDTO.getMaKh().trim() + "%");
        }
        if (searchRequestDTO.getIsDaXuLy() != null) {
            where.append(" AND DONHANG.IsDaXuLy = :isDaXuLy");
            params.put("isDaXuLy", searchRequestDTO.getIsDaXuLy());
        }
        if (searchRequestDTO.getTuNgay() != null) {
            where.append(" AND DONHANG.Ngay >= :tuNgay");
            params.put("tuNgay", searchRequestDTO.getTuNgay());
        }
        if (searchRequestDTO.getDenNgay() != null) {
            where.append(" AND DONHANG.Ngay <= :denNgay");
            params.put("denNgay", searchRequestDTO.getDenNgay());
        }
        if (searchRequestDTO.getStatus() != null) {
            where.append(" AND DONHANG.Status = :status");
            params.put("status", searchRequestDTO.getStatus().name());
        }

        String countSql = "SELECT COUNT(*) FROM DONHANG" + where;
        Query countQuery = em.createNativeQuery(countSql);
        params.forEach(countQuery::setParameter);
        long totalElements = ((Number) countQuery.getSingleResult()).longValue();

        String dataSql = "SELECT DONHANG.* FROM DONHANG"
                + where
                + " ORDER BY DONHANG.Ngay DESC, DONHANG.Id DESC"
                + " OFFSET " + pageable.getOffset()
                + " ROWS FETCH NEXT " + pageable.getPageSize()
                + " ROWS ONLY";

        Query dataQuery = em.createNativeQuery(dataSql, OrdersEntity.class);
        params.forEach(dataQuery::setParameter);
        List<OrdersEntity> resultList = dataQuery.getResultList();

        return new PageImpl<>(resultList, pageable, totalElements);
    }
}
