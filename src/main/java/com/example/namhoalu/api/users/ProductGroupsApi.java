package com.example.namhoalu.api.users;

import com.example.namhoalu.service.ProductGroupsService;
import com.example.namhoalu.service.model.products_groups.ProductGroupsCreateRequestDTO;
import com.example.namhoalu.service.model.products_groups.ProductGroupsResponseDTO;
import com.example.namhoalu.service.model.products_groups.ProductGroupsSearchRequestDTO;
import com.example.namhoalu.service.model.products_groups.ProductGroupsUpdateRequestDTO;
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

    @GetMapping("/api/users/product-groups")
    public ResponseEntity<List<ProductGroupsResponseDTO>> getProductGroupsDynamic(ProductGroupsSearchRequestDTO productGroupsSearchRequestDTO) {
        List<ProductGroupsResponseDTO> productGroupsResponseDTOS = productGroupsService.getActiveProductGroupsDynamic(productGroupsSearchRequestDTO);
        return ResponseEntity.ok().body(productGroupsResponseDTOS);
    }

    @GetMapping("/api/users/product-groups/inactive")
    public ResponseEntity<List<ProductGroupsResponseDTO>> getInactiveProductGroupsDynamic(ProductGroupsSearchRequestDTO productGroupsSearchRequestDTO) {
        List<ProductGroupsResponseDTO> productGroupsResponseDTOS = productGroupsService.getInactiveProductGroupsDynamic(productGroupsSearchRequestDTO);
        return ResponseEntity.ok().body(productGroupsResponseDTOS);
    }

    @GetMapping("/api/users/product-groups/{id}")
    public ResponseEntity<ProductGroupsResponseDTO> getAProductGroup(@PathVariable(value = "id") Integer id) {
        ProductGroupsResponseDTO productGroupsResponseDTO = productGroupsService.getAProductGroup(id);
        return ResponseEntity.ok().body(productGroupsResponseDTO);
    }

    @PutMapping("/api/users/product-groups/{id}")
    public ResponseEntity<ProductGroupsResponseDTO> updateAProductGroup(@PathVariable(value = "id") Integer id, @RequestBody @Valid ProductGroupsUpdateRequestDTO productGroupsUpdateRequestDTO) {
        ProductGroupsResponseDTO productGroupsResponseDTO = productGroupsService.updateAProductGroup(id, productGroupsUpdateRequestDTO);
        return ResponseEntity.status(HttpStatus.OK).body(productGroupsResponseDTO);
    }

    @PostMapping("/api/users/product-groups")
    public ResponseEntity<ProductGroupsResponseDTO> createAProductGroup(@RequestBody @Valid ProductGroupsCreateRequestDTO productGroupsCreateRequestDTO) {
        ProductGroupsResponseDTO productGroupsResponseDTO = productGroupsService.createAProductGroup(productGroupsCreateRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(productGroupsResponseDTO);
    }

    @DeleteMapping("/api/users/product-groups/{id}")
    public ResponseEntity<?> deleteAProductGroup(@PathVariable(value = "id") Integer id) {
        productGroupsService.deleteAProductGroup(id);
        return ResponseEntity.noContent().build();
    }

    // api dùng để xóa tất cả products trong productgroup này
    @DeleteMapping("/api/users/product-groups/{id}/products")
    public ResponseEntity<Void> deleteAllProductsInProductGroup(@PathVariable(value = "id") Integer id) {
        productGroupsService.deleteAllProductsInProductGroup(id);
        return ResponseEntity.noContent().build();
    }
}
