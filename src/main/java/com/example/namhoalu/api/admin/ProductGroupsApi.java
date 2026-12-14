package com.example.namhoalu.api.admin;

import com.example.namhoalu.service.ProductGroupsService;
import com.example.namhoalu.service.model.products_groups.ProductGroupsResponseDTO;
import com.example.namhoalu.service.model.products_groups.ProductGroupsSearchRequestDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProductGroupsApi {
    @Autowired
    private ProductGroupsService productGroupsService;

    @GetMapping("/api/admin/product-groups")
    public ResponseEntity<List<ProductGroupsResponseDTO>> getProductGroupsDynamic(ProductGroupsSearchRequestDTO productGroupsSearchRequestDTO) {
        List<ProductGroupsResponseDTO> productGroupsResponseDTOS = productGroupsService.getProductGroupsDynamic(productGroupsSearchRequestDTO);
        return ResponseEntity.ok().body(productGroupsResponseDTOS);
    }
}
