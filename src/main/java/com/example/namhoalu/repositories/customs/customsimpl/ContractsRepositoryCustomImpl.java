package com.example.namhoalu.repositories.customs.customsimpl;

import com.example.namhoalu.repositories.customs.ContractsRepositoryCustom;
import com.example.namhoalu.repositories.entity.ContractsEntity;
import com.example.namhoalu.service.model.contracts.ContractsSearchRequestDTO;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

import java.util.List;

@Repository
public class ContractsRepositoryCustomImpl implements ContractsRepositoryCustom {
    @PersistenceContext
    private EntityManager em;

    public Page<ContractsEntity> findContractsDynamic(ContractsSearchRequestDTO contractsSearchRequestDTO, Pageable pageable) {

        StringBuilder sql = new StringBuilder("select HOPDONGTHUEKHO.* from HOPDONGTHUEKHO ");
        StringBuilder join = new StringBuilder();
        StringBuilder where = new StringBuilder();

        if (StringUtils.hasText(contractsSearchRequestDTO.getSoHopDong())) {
            where.append(" and So like N'%" + contractsSearchRequestDTO.getSoHopDong() + "%'");
        }
        if (contractsSearchRequestDTO.getNgay() != null) {
            where.append(" and Ngay = '" + contractsSearchRequestDTO.getNgay() + "'");
        }
        if (StringUtils.hasText(contractsSearchRequestDTO.getMaKh()) || StringUtils.hasText(contractsSearchRequestDTO.getTenKh())) {
            join.append(" join KHACHHANG on KHACHHANG.MaKH = HOPDONGTHUEKHO.MaKH");
            if (StringUtils.hasText(contractsSearchRequestDTO.getMaKh())) {
                where.append(" and KHACHHANG.MaKH like N'%" + contractsSearchRequestDTO.getMaKh() + "%'");
            }
            if (StringUtils.hasText(contractsSearchRequestDTO.getTenKh())) {
                where.append(" and KHACHHANG.TenKH like N'%" + contractsSearchRequestDTO.getTenKh() + "%'");
            }
        }
        if (contractsSearchRequestDTO.getDienTich() != null) {
            where.append(" and DienTich = " + contractsSearchRequestDTO.getDienTich());
        }
        if (contractsSearchRequestDTO.getKhoiLuongMotMetVuong() != null) {
            where.append(" and KL1MetVuong = " + contractsSearchRequestDTO.getKhoiLuongMotMetVuong());
        }
        if (contractsSearchRequestDTO.getGiaThue() != null) {
            where.append(" and GiaThue = " + contractsSearchRequestDTO.getGiaThue());
        }
        if (contractsSearchRequestDTO.getGiaThueVuotMotMetVuong() != null) {
            where.append(" and GiaThueVuot1MetVuong = " + contractsSearchRequestDTO.getGiaThueVuotMotMetVuong());
        }
        if (contractsSearchRequestDTO.getChiPhiNhap() != null) {
            where.append(" and ChiPhiNhap = " + contractsSearchRequestDTO.getChiPhiNhap());
        }
        if (contractsSearchRequestDTO.getChiPhiXuat() != null) {
            where.append(" and ChiPhiXuat = " + contractsSearchRequestDTO.getChiPhiXuat());
        }
        if (contractsSearchRequestDTO.getTuNgay() != null) {
            where.append(" and TuNgay = '" + contractsSearchRequestDTO.getTuNgay() + "'");
        }
        if (contractsSearchRequestDTO.getDenNgay() != null) {
            where.append(" and DenNgay = '" + contractsSearchRequestDTO.getDenNgay() + "'");
        }
        if (contractsSearchRequestDTO.getNgayThanhLy() != null) {
            where.append(" and NgayThanhLy='" + contractsSearchRequestDTO.getNgayThanhLy() + "'");
        }
        if (contractsSearchRequestDTO.getStatus() != null) {
            where.append(" and status='" + contractsSearchRequestDTO.getStatus().name() + "'");
        }

        StringBuilder countSql = new StringBuilder("select count(*) from HOPDONGTHUEKHO");
        countSql.append(join).append(" where 1=1 ").append(where);

        Query countQuery = em.createNativeQuery(countSql.toString());
        long totalElements = ((Number) countQuery.getSingleResult()).longValue();

        sql.append(join).append(" where 1=1 ").append(where);
        sql.append(" ORDER BY MaKH ASC OFFSET ")
                .append(pageable.getOffset())
                .append(" ROWS FETCH NEXT ")
                .append(pageable.getPageSize())
                .append(" ROWS ONLY");
        Query query = em.createNativeQuery(sql.toString(), ContractsEntity.class);

        List<ContractsEntity> contractsEntities = query.getResultList();
        return new PageImpl<>(contractsEntities, pageable, totalElements);
    }
}
