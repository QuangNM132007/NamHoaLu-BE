package com.example.namhoalu.api.users;

import com.example.namhoalu.service.ProductsService;
import com.example.namhoalu.service.model.products.ProductsRequestDTO;
import com.example.namhoalu.service.model.products.ProductsResponseDTO;
import com.example.namhoalu.service.model.products.ProductsSearchRequestDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductsApi {
    @Autowired
    private ProductsService productsService;

    @GetMapping("/api/users/products")
    public ResponseEntity<List<ProductsResponseDTO>> findProductsDynamic(ProductsSearchRequestDTO productsSearchRequestDTO) {
        List<ProductsResponseDTO> productsResponseDTOS = productsService.findProductsDynamic(productsSearchRequestDTO);
        return ResponseEntity.ok().body(productsResponseDTOS);
    }

    @GetMapping("/api/users/products/{id}")
    public ResponseEntity<ProductsResponseDTO> findAProduct(@PathVariable(value = "id") Integer id) {
        ProductsResponseDTO productsResponseDTO = productsService.findAProduct(id);
        return ResponseEntity.ok().body(productsResponseDTO);
    }

    @PostMapping("/api/users/products")
    public ResponseEntity<ProductsResponseDTO> createAProduct(@Valid @RequestBody ProductsRequestDTO productsRequestDTO) {
        ProductsResponseDTO productsResponseDTO = productsService.createAProduct(productsRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(productsResponseDTO);
    }


    @PutMapping("/api/users/products/{id}")
    public ResponseEntity<ProductsResponseDTO> updateAProduct(@Valid @RequestBody ProductsRequestDTO productsRequestDTO, @PathVariable(value = "id") Integer id) {
        ProductsResponseDTO productsResponseDTO = productsService.updateAProduct(id, productsRequestDTO);
        return ResponseEntity.ok().body(productsResponseDTO);
    }

    @DeleteMapping("/api/users/products/{id}")
    public ResponseEntity<ProductsResponseDTO> deleteAProduct(@PathVariable(value = "id") Integer id) {
        productsService.deleteAProduct(id);
        return ResponseEntity.noContent().build();
    }
}
