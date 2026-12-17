package com.example.namhoalu.repositories;

import com.example.namhoalu.repositories.customs.ProductsRepositoryCustom;
import com.example.namhoalu.repositories.entity.ProductsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductsRepository extends JpaRepository<ProductsEntity, Integer>, ProductsRepositoryCustom {
}
