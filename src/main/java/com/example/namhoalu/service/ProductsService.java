package com.example.namhoalu.service;

import com.example.namhoalu.service.model.products.ProductsCreateRequestDTO;
import com.example.namhoalu.service.model.products.ProductsResponseDTO;
import com.example.namhoalu.service.model.products.ProductsSearchRequestDTO;
import com.example.namhoalu.service.model.products.ProductsUpdateRequestDTO;

import java.util.List;

public interface ProductsService {
    List<ProductsResponseDTO> findProductsDynamic(ProductsSearchRequestDTO productsSearchRequestDTO);

    ProductsResponseDTO findAProduct(Integer id);

    ProductsResponseDTO createAProduct(ProductsCreateRequestDTO productsCreateRequestDTO);

    ProductsResponseDTO updateAProduct(Integer id, ProductsUpdateRequestDTO productsUpdateRequestDTO);

    void deleteAProduct(Integer id);
}
