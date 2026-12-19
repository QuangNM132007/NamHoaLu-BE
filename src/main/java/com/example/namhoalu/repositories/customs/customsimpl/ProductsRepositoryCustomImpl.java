package com.example.namhoalu.repositories.customs.customsimpl;

import com.example.namhoalu.repositories.customs.ProductsRepositoryCustom;
import com.example.namhoalu.repositories.entity.ProductsEntity;
import com.example.namhoalu.service.model.products.ProductsSearchRequestDTO;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

import java.util.List;

@Repository
public class ProductsRepositoryCustomImpl implements ProductsRepositoryCustom {
    @PersistenceContext
    private EntityManager em;

    @Override
    public List<ProductsEntity> findProductsDynamic(ProductsSearchRequestDTO productsSearchRequestDTO) {
        StringBuilder sql = new StringBuilder("select HANGHOA.* from HANGHOA join NHOMHANGHOA on HANGHOA.MaNhomHangHoa = NHOMHANGHOA.MaNhomHangHoa where 1=1 ");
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
        return em.createNativeQuery(sql.toString(), ProductsEntity.class).getResultList();
    }
}
