package com.example.namhoalu.api.admin;

import com.example.namhoalu.service.ProductGroupsService;
import com.example.namhoalu.service.model.products_groups.ProductGroupsRequestDTO;
import com.example.namhoalu.service.model.products_groups.ProductGroupsResponseDTO;
import com.example.namhoalu.service.model.products_groups.ProductGroupsSearchRequestDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

    @GetMapping("/api/admin/product-groups/{id}")
    public ResponseEntity<ProductGroupsResponseDTO> getAProductGroup(@PathVariable(value = "id") Integer id) {
        ProductGroupsResponseDTO productGroupsResponseDTO = productGroupsService.getAProductGroup(id);
        return ResponseEntity.ok().body(productGroupsResponseDTO);
    }

    @PutMapping("/api/admin/product-groups/{id}")
    public ResponseEntity<ProductGroupsResponseDTO> updateAProductGroup(@PathVariable(value = "id") Integer id, @RequestBody @Valid ProductGroupsRequestDTO productGroupsRequestDTO) {
        ProductGroupsResponseDTO productGroupsResponseDTO = productGroupsService.updateAProductGroup(id, productGroupsRequestDTO);
        return ResponseEntity.status(HttpStatus.OK).body(productGroupsResponseDTO);
    }

    @PostMapping("/api/admin/product-groups")
    public ResponseEntity<ProductGroupsResponseDTO> createAProductGroup(@RequestBody @Valid ProductGroupsRequestDTO productGroupsRequestDTO) {
        ProductGroupsResponseDTO productGroupsResponseDTO = productGroupsService.createAProductGroup(productGroupsRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(productGroupsResponseDTO);
    }

    @DeleteMapping("/api/admin/product-groups/{id}")
    public ResponseEntity<?> deleteAProductGroup(@PathVariable(value = "id") Integer id) {
        productGroupsService.deleteAProductGroup(id);
        return ResponseEntity.noContent().build();
    }
}
