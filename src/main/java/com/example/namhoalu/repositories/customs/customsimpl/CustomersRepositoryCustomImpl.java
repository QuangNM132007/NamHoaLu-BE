package com.example.namhoalu.repositories.customs.customsimpl;

import com.example.namhoalu.repositories.customs.CustomersRepositoryCustom;
import com.example.namhoalu.repositories.entity.CustomersEntity;
import com.example.namhoalu.service.model.CustomersRequestDTO;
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
public class CustomersRepositoryCustomImpl implements CustomersRepositoryCustom {

    @PersistenceContext
    private EntityManager em;

    @Override
    public Page<CustomersEntity> getCustomersDynamic(CustomersRequestDTO customersRequestDTO, Pageable pageable) {
        StringBuilder sql = new StringBuilder("select KHACHHANG.* from KHACHHANG where 1=1");
        StringBuilder where = new StringBuilder();

        if (StringUtils.hasText(customersRequestDTO.getMaKh())) {
            where.append(" and MaKH like N'%" + customersRequestDTO.getMaKh() + "%'");
        }
        if (StringUtils.hasText(customersRequestDTO.getTenKh())) {
            where.append(" and TenKH like N'%" + customersRequestDTO.getTenKh() + "%'");
        }

        if (StringUtils.hasText(customersRequestDTO.getDiaChi())) {
            where.append(" and DiaChi like N'%" + customersRequestDTO.getDiaChi() + "%'");
        }
        if (StringUtils.hasText(customersRequestDTO.getMst())) {
            where.append(" and MST like N'%" + customersRequestDTO.getMst() + "%'");
        }
        if (StringUtils.hasText(customersRequestDTO.getDienThoai())) {
            where.append(" and DienThoai like N'%" + customersRequestDTO.getDienThoai() + "%'");
        }
        if (StringUtils.hasText(customersRequestDTO.getDaiDien())) {
            where.append(" and DaiDien like N'%" + customersRequestDTO.getDaiDien() + "%'");
        }
        if (StringUtils.hasText(customersRequestDTO.getCccd())) {
            where.append(" and CCCD like N'%" + customersRequestDTO.getCccd() + "%'");
        }
        if (customersRequestDTO.getCreatedDate() != null) {
            where.append(" and CreatedDate like '%" + customersRequestDTO.getCreatedDate() + "%'");
        }


        String countSql = "select count(*) from KHACHHANG where 1=1" + where;
        Query queryCount = em.createNativeQuery(countSql);
        long totalElements = ((Number) queryCount.getSingleResult()).longValue();

        sql.append(where);
        sql.append(" ORDER BY MaKH ASC OFFSET ")
                .append(pageable.getOffset())
                .append(" ROWS FETCH NEXT ")
                .append(pageable.getPageSize())
                .append(" ROWS ONLY");
        Query query = em.createNativeQuery(sql.toString(), CustomersEntity.class);
        List<CustomersEntity> customersEntityList = query.getResultList();

        return new PageImpl<>(customersEntityList, pageable, totalElements);
    }
}

/*
- EntityManager.createNativeQuery(...) không tự chèn phân trang: Khác với các hàm có sẵn của JpaRepository (như findAll(pageable)), khi bạn tự nối chuỗi SQL bằng StringBuilder, Spring Data sẽ gửi nguyên văn câu SQL của bạn xuống SQL Server. Nếu thiếu OFFSET ... FETCH, SQL Server sẽ kéo toàn bộ hàng ngàn dòng lên RAM rồi mới nhét vào PageImpl -> mất tác dụng phân trang.

- Đặc thù bắt buộc của SQL Server: Trong T-SQL (SQL Server), từ khóa OFFSET ... ROWS FETCH NEXT ... ROWS ONLY bắt buộc phải đi kèm mệnh đề ORDER BY ngay phía trước. Nếu thiếu ORDER BY MaKH ASC, SQL Server sẽ báo lỗi cú pháp ngay lập tức (Invalid usage of the option NEXT in the FETCH statement).

*/
