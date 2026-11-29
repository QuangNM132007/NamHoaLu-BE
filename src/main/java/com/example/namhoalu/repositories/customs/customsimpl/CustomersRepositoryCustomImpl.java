package com.example.namhoalu.repositories.customs.customsimpl;

import com.example.namhoalu.repositories.customs.CustomersRepositoryCustom;
import com.example.namhoalu.repositories.entity.CustomersEntity;
import com.example.namhoalu.service.model.CustomersRequestDTO;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

import java.util.List;

@Repository
public class CustomersRepositoryCustomImpl implements CustomersRepositoryCustom {

    @PersistenceContext
    private EntityManager em;

    @Override
    public List<CustomersEntity> findCustomersDynamic(CustomersRequestDTO customersRequestDTO) {
        StringBuilder sql = new StringBuilder("select KHACHHANG.* from KHACHHANG where 1=1");
        StringBuilder where = new StringBuilder();

        if (StringUtils.hasText(customersRequestDTO.getMaKh())) {
            where.append(" and MaKH like '%" + customersRequestDTO.getMaKh() + "%'");
        }
        if (StringUtils.hasText(customersRequestDTO.getTenKh())) {
            where.append(" and TenKH like '%" + customersRequestDTO.getTenKh() + "%'");
        }

        if (StringUtils.hasText(customersRequestDTO.getDiaChi())) {
            where.append(" and DiaChi like '%" + customersRequestDTO.getDiaChi() + "%'");
        }
        if (StringUtils.hasText(customersRequestDTO.getMst())) {
            where.append(" and MST like '%" + customersRequestDTO.getMst() + "%'");
        }
        if (StringUtils.hasText(customersRequestDTO.getDienThoai())) {
            where.append(" and DienThoai like '%" + customersRequestDTO.getDienThoai() + "%'");
        }
        if (StringUtils.hasText(customersRequestDTO.getDaiDien())) {
            where.append(" and DaiDien like '%" + customersRequestDTO.getDaiDien() + "%'");
        }
        if (StringUtils.hasText(customersRequestDTO.getCccd())) {
            where.append(" and CCCD like '%" + customersRequestDTO.getCccd() + "%'");
        }
        if (customersRequestDTO.getCreatedDate() != null) {
            where.append(" and CreatedDate like '%" + customersRequestDTO.getCreatedDate() + "%'");
        }

        sql.append(where);
        Query query = em.createNativeQuery(sql.toString(), CustomersEntity.class);

        return query.getResultList();
    }
}
