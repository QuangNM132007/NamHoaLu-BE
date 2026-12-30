package com.example.namhoalu.repositories.customs.customsimpl;

import com.example.namhoalu.repositories.customs.VehiclesRepositoryCustom;
import com.example.namhoalu.repositories.entity.VehiclesEntity;
import com.example.namhoalu.service.model.vehicles.VehiclesSearchRequestDTO;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

import java.util.List;

@Repository
public class VehiclesRepositoryCustomImpl implements VehiclesRepositoryCustom {

    @PersistenceContext
    private EntityManager em;

    @Override
    public List<VehiclesEntity> findVehiclesDynamic(VehiclesSearchRequestDTO vehiclesSearchRequestDTO) {
        StringBuilder sql = new StringBuilder("select XE.* FROM XE WHERE 1=1 ");
        StringBuilder where = new StringBuilder();

        if (StringUtils.hasText(vehiclesSearchRequestDTO.getSoXe())) {
            where.append(" and SoXe like N'%" + vehiclesSearchRequestDTO.getSoXe() + "%'");
        }
        if (StringUtils.hasText(vehiclesSearchRequestDTO.getLoaiXe())) {
            where.append(" and LoaiXe like N'%" + vehiclesSearchRequestDTO.getLoaiXe() + "%'");
        }
        if (vehiclesSearchRequestDTO.getTaiTrong() != null) {
            where.append(" and TaiTrong =" + vehiclesSearchRequestDTO.getTaiTrong());
        }
        if (vehiclesSearchRequestDTO.getStatus() != null) {
            where.append(" and Status = '" + vehiclesSearchRequestDTO.getStatus().name() + "'");
        }
        sql.append(where);
        Query query = em.createNativeQuery(sql.toString(), VehiclesEntity.class);
        return query.getResultList();
    }
}
