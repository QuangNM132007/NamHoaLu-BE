package com.example.namhoalu.service;

import com.example.namhoalu.service.model.products.ProductsCreateRequestDTO;
import com.example.namhoalu.service.model.products.ProductsResponseDTO;
import com.example.namhoalu.service.model.products.ProductsSearchRequestDTO;
import com.example.namhoalu.service.model.products.ProductsUpdateRequestDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProductsService {
    Page<ProductsResponseDTO> findActiveProductsDynamic(ProductsSearchRequestDTO productsSearchRequestDTO, Pageable pageable);

    Page<ProductsResponseDTO> findInactiveProductsDynamic(ProductsSearchRequestDTO productsSearchRequestDTO, Pageable pageable);

    ProductsResponseDTO findAProduct(Integer id);

    ProductsResponseDTO createAProduct(ProductsCreateRequestDTO productsCreateRequestDTO);

    ProductsResponseDTO updateAProduct(Integer id, ProductsUpdateRequestDTO productsUpdateRequestDTO);

    void deleteAProduct(Integer id);
}
