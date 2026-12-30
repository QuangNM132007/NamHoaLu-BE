package com.example.namhoalu.repositories.customs;

import com.example.namhoalu.repositories.entity.ProductsEntity;
import com.example.namhoalu.service.model.products.ProductsSearchRequestDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProductsRepositoryCustom {
    Page<ProductsEntity> findProductsDynamic(ProductsSearchRequestDTO productsSearchRequestDTO, Pageable pageable);
}
