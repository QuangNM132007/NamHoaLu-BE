package com.example.namhoalu.repositories.customs.customsimpl;

import com.example.namhoalu.repositories.customs.RoutesRepositoryCustom;
import com.example.namhoalu.repositories.entity.RoutesEntity;
import com.example.namhoalu.service.model.routes.RoutesSearchRequestDTO;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

import java.util.List;

@Repository
public class RoutesRepositoryCustomImpl implements RoutesRepositoryCustom {

    @PersistenceContext
    private EntityManager em;

    @Override
    public List<RoutesEntity> findRoutesDynamic(RoutesSearchRequestDTO routesSearchRequestDTO) {
        StringBuilder sql = new StringBuilder("select CUNGDUONG.* FROM CUNGDUONG WHERE 1=1 ");
        StringBuilder where = new StringBuilder();

        if (StringUtils.hasText(routesSearchRequestDTO.getTenCungDuong())) {
            where.append(" and TenCungDuong like N'%" + routesSearchRequestDTO.getTenCungDuong() + "%'");
        }
        if (routesSearchRequestDTO.getCuocPhi() != null) {
            where.append(" and CuocPhi = " + routesSearchRequestDTO.getCuocPhi());
        }
        if (routesSearchRequestDTO.getKhoangCach() != null) {
            where.append(" and KhoangCach = " + routesSearchRequestDTO.getKhoangCach());
        }
        if (routesSearchRequestDTO.getTaiTrongXe() != null) {
            where.append(" and TaiTrongXe = " + routesSearchRequestDTO.getTaiTrongXe());
        }
        if (routesSearchRequestDTO.getStatus() != null) {
            where.append(" and Status = '" + routesSearchRequestDTO.getStatus().name() + "'");
        }

        sql.append(where);
        Query query = em.createNativeQuery(sql.toString(), RoutesEntity.class);
        return query.getResultList();
    }
}
