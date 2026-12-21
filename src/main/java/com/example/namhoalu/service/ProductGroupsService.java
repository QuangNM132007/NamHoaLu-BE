package com.example.namhoalu.service;

import com.example.namhoalu.service.model.products_groups.ProductGroupsCreateRequestDTO;
import com.example.namhoalu.service.model.products_groups.ProductGroupsResponseDTO;
import com.example.namhoalu.service.model.products_groups.ProductGroupsSearchRequestDTO;
import com.example.namhoalu.service.model.products_groups.ProductGroupsUpdateRequestDTO;

import java.util.List;

public interface ProductGroupsService {
    List<ProductGroupsResponseDTO> getActiveProductGroupsDynamic(ProductGroupsSearchRequestDTO productGroupsSearchRequestDTO);

    List<ProductGroupsResponseDTO> getInactiveProductGroupsDynamic(ProductGroupsSearchRequestDTO productGroupsSearchRequestDTO);

    ProductGroupsResponseDTO getAProductGroup(Integer id);

    ProductGroupsResponseDTO updateAProductGroup(Integer id, ProductGroupsUpdateRequestDTO productGroupsUpdateRequestDTO);

    ProductGroupsResponseDTO createAProductGroup(ProductGroupsCreateRequestDTO productGroupsCreateRequestDTO);

    void deleteAProductGroup(Integer id);

    void deleteAllProductsInProductGroup(Integer id);

}
