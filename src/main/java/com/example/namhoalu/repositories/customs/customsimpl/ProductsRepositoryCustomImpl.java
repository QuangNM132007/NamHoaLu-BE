package com.example.namhoalu.repositories.customs.customsimpl;

import com.example.namhoalu.repositories.customs.ProductsRepositoryCustom;
import com.example.namhoalu.repositories.entity.ProductsEntity;
import com.example.namhoalu.service.model.products.ProductsSearchRequestDTO;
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
public class ProductsRepositoryCustomImpl implements ProductsRepositoryCustom {
    @PersistenceContext
    private EntityManager em;

    @Override
    public Page<ProductsEntity> findProductsDynamic(ProductsSearchRequestDTO productsSearchRequestDTO, Pageable pageable) {
        StringBuilder sql = new StringBuilder("select HANGHOA.* from HANGHOA join NHOMHANGHOA on HANGHOA.MaNhomHangHoa = NHOMHANGHOA.MaNhomHangHoa where 1=1 ");

        StringBuilder countSql = new StringBuilder("select count(*) from HANGHOA join NHOMHANGHOA on HANGHOA.MaNhomHangHoa = NHOMHANGHOA.MaNhomHangHoa where 1=1 ");

        StringBuilder where = new StringBuilder();

        if (StringUtils.hasText(productsSearchRequestDTO.getTenHangHoa())) {
            where.append(" and HANGHOA.TenHH like N'%" + productsSearchRequestDTO.getTenHangHoa().trim() + "%'");
        }

        if (StringUtils.hasText(productsSearchRequestDTO.getDonViTinh())) {
            where.append(" and HANGHOA.dvt like N'%" + productsSearchRequestDTO.getDonViTinh().trim() + "%'");
        }

        if (productsSearchRequestDTO.getDai() != null) {
            where.append(" and HANGHOA.Dai = " + productsSearchRequestDTO.getDai());
        }
        if (productsSearchRequestDTO.getRong() != null) {
            where.append(" and HANGHOA.Rong = " + productsSearchRequestDTO.getRong());
        }
        if (productsSearchRequestDTO.getCao() != null) {
            where.append(" and HANGHOA.Cao = " + productsSearchRequestDTO.getCao());
        }
        if (productsSearchRequestDTO.getKhoiLuong() != null) {
            where.append(" and HANGHOA.KhoiLuong = " + productsSearchRequestDTO.getKhoiLuong());
        }

        if (StringUtils.hasText(productsSearchRequestDTO.getTenNhomHangHoa())) {
            where.append(" and NHOMHANGHOA.TenNhomHangHoa like N'%" + productsSearchRequestDTO.getTenNhomHangHoa().trim() + "%'");
        }

        if (productsSearchRequestDTO.getStatus() != null) {
            where.append(" and HANGHOA.status = '" + productsSearchRequestDTO.getStatus().name() + "'");
        }

        sql.append(where);
        countSql.append(where);

        Query countQuery = em.createNativeQuery(countSql.toString());
        long totalElements = ((Number) countQuery.getSingleResult()).longValue();
        sql.append(" ORDER BY HANGHOA.MaHangHoa ASC OFFSET ")
                .append(pageable.getOffset())
                .append(" ROWS FETCH NEXT ")
                .append(pageable.getPageSize())
                .append(" ROWS ONLY");

        Query query = em.createNativeQuery(sql.toString(), ProductsEntity.class);
        List<ProductsEntity> productsEntities = query.getResultList();

        return new PageImpl<>(productsEntities, pageable, totalElements);
    }
}
