package com.example.namhoalu.repositories.customs;

import com.example.namhoalu.service.model.products.ProductsResponseDTO;
import com.example.namhoalu.service.model.products.ProductsSearchRequestDTO;

import java.util.List;

public interface ProductsRepositoryCustom {
    List<ProductsResponseDTO> findProductsDynamic(ProductsSearchRequestDTO productsSearchRequestDTO);
}
