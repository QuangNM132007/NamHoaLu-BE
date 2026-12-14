package com.example.namhoalu.repositories;

import com.example.namhoalu.repositories.entity.ProductGroupsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProductGroupsRepository extends JpaRepository<ProductGroupsEntity, Integer> {


    Optional<ProductGroupsEntity> findByTenNhomHangHoaContaining(String tenNhomHangHoa);
}
