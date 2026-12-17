package com.example.namhoalu.service;

import com.example.namhoalu.service.model.products.ProductsRequestDTO;
import com.example.namhoalu.service.model.products.ProductsResponseDTO;
import com.example.namhoalu.service.model.products.ProductsSearchRequestDTO;

import java.util.List;

public interface ProductsService {
    List<ProductsResponseDTO> findProductsDynamic(ProductsSearchRequestDTO productsSearchRequestDTO);

    ProductsResponseDTO findAProduct(Integer id);

    ProductsResponseDTO createAProduct(ProductsRequestDTO productsRequestDTO);

    ProductsResponseDTO updateAProduct(Integer id, ProductsRequestDTO productsRequestDTO);

    void deleteAProduct(Integer id);
}
