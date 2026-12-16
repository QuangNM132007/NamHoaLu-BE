package com.example.namhoalu.service;

import com.example.namhoalu.service.model.products_groups.ProductGroupsRequestDTO;
import com.example.namhoalu.service.model.products_groups.ProductGroupsResponseDTO;
import com.example.namhoalu.service.model.products_groups.ProductGroupsSearchRequestDTO;

import java.util.List;

public interface ProductGroupsService {
    List<ProductGroupsResponseDTO> getProductGroupsDynamic(ProductGroupsSearchRequestDTO productGroupsSearchRequestDTO);

    ProductGroupsResponseDTO getAProductGroup(Integer id);

    ProductGroupsResponseDTO updateAProductGroup(Integer id, ProductGroupsRequestDTO productGroupsRequestDTO);

    ProductGroupsResponseDTO createAProductGroup(ProductGroupsRequestDTO productGroupsRequestDTO);

    void deleteAProductGroup(Integer id);

}
