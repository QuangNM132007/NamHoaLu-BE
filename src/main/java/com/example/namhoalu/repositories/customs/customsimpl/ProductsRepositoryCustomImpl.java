package com.example.namhoalu.repositories.customs.customsimpl;

import com.example.namhoalu.repositories.customs.ProductsRepositoryCustom;
import com.example.namhoalu.service.model.products.ProductsResponseDTO;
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
    public List<ProductsResponseDTO> findProductsDynamic(ProductsSearchRequestDTO productsSearchRequestDTO) {
        StringBuilder sql = new StringBuilder("select HANGHOA.* from HANGHOA join NHOMHANGHOA on HANGHOA.MaNhomHangHoa = NHOMHANGHOA.MaNhomHangHoa where 1=1 ");
        StringBuilder where = new StringBuilder();

        if (StringUtils.hasText(productsSearchRequestDTO.getTenHangHoa())) {
            where.append("and TenHH like '%" + productsSearchRequestDTO.getTenHangHoa() + "%'");
        }

        if (StringUtils.hasText(productsSearchRequestDTO.getDonViTinh())) {
            where.append("and dvt like '%" + productsSearchRequestDTO.getDonViTinh() + "%'");
        }

        if (productsSearchRequestDTO.getDai() != null) {
            where.append("and Dai = " + productsSearchRequestDTO.getDai());
        }
        if (productsSearchRequestDTO.getRong() != null) {
            where.append("and Rong = " + productsSearchRequestDTO.getRong());
        }
        if (productsSearchRequestDTO.getCao() != null) {
            where.append("and Cao = " + productsSearchRequestDTO.getCao());
        }
        if (productsSearchRequestDTO.getKhoiLuong() != null) {
            where.append("and KhoiLuong = " + productsSearchRequestDTO.getKhoiLuong());
        }

        if (StringUtils.hasText(productsSearchRequestDTO.getTenNhomHangHoa())) {
            where.append("and TenNhomHangHoa like '%" + productsSearchRequestDTO.getTenNhomHangHoa() + "%'");
        }

        sql.append(where);
        return em.createNativeQuery(sql.toString()).getResultList();
    }
}
