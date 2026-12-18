package com.example.namhoalu.repositories.customs;

import com.example.namhoalu.repositories.entity.ProductsEntity;
import com.example.namhoalu.service.model.products.ProductsSearchRequestDTO;

import java.util.List;

public interface ProductsRepositoryCustom {
    List<ProductsEntity> findProductsDynamic(ProductsSearchRequestDTO productsSearchRequestDTO);
}
