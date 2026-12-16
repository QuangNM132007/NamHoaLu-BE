package com.example.namhoalu.repositories;

import com.example.namhoalu.repositories.entity.ProductGroupsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductGroupsRepository extends JpaRepository<ProductGroupsEntity, Integer> {


    List<ProductGroupsEntity> findByTenNhomHangHoaContaining(String tenNhomHangHoa);
}
