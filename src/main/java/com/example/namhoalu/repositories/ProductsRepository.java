package com.example.namhoalu.repositories;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import com.example.namhoalu.repositories.customs.ProductsRepositoryCustom;
import com.example.namhoalu.repositories.entity.ProductsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductsRepository extends JpaRepository<ProductsEntity, Integer>, ProductsRepositoryCustom {
    long countByStatusAndProductGroupsEntity_MaNhomHangHoa(ActiveInactiveStatus status, Integer maNhomHangHoa);

    List<ProductsEntity> findAllByProductGroupsEntity_MaNhomHangHoa(Integer id);
}
