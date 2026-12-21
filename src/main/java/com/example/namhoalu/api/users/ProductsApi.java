package com.example.namhoalu.api.users;

import com.example.namhoalu.service.ProductsService;
import com.example.namhoalu.service.model.products.ProductsCreateRequestDTO;
import com.example.namhoalu.service.model.products.ProductsResponseDTO;
import com.example.namhoalu.service.model.products.ProductsSearchRequestDTO;
import com.example.namhoalu.service.model.products.ProductsUpdateRequestDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class ProductsApi {
    @Autowired
    private ProductsService productsService;

    @GetMapping("/api/users/products")
    public ResponseEntity<Page<ProductsResponseDTO>> findProductsDynamic(ProductsSearchRequestDTO productsSearchRequestDTO, @PageableDefault(
            page = 0, size = 10, sort = "maHangHoa",
            direction = Sort.Direction.ASC
    ) Pageable pageable) {
        Page<ProductsResponseDTO> productsResponseDTOS = productsService.findActiveProductsDynamic(productsSearchRequestDTO, pageable);
        return ResponseEntity.ok().body(productsResponseDTOS);
    }

    @GetMapping("/api/users/products/inactive")
    public ResponseEntity<Page<ProductsResponseDTO>> findInactiveProductsDynamic(ProductsSearchRequestDTO productsSearchRequestDTO, @PageableDefault(
            page = 0, size = 10, sort = "maHangHoa",
            direction = Sort.Direction.ASC
    ) Pageable pageable) {
        Page<ProductsResponseDTO> productsResponseDTOS = productsService.findInactiveProductsDynamic(productsSearchRequestDTO, pageable);
        return ResponseEntity.ok().body(productsResponseDTOS);
    }

    @GetMapping("/api/users/products/{id}")
    public ResponseEntity<ProductsResponseDTO> findAProduct(@PathVariable(value = "id") Integer id) {
        ProductsResponseDTO productsResponseDTO = productsService.findAProduct(id);
        return ResponseEntity.ok().body(productsResponseDTO);
    }

    @PostMapping("/api/users/products")
    public ResponseEntity<ProductsResponseDTO> createAProduct(@Valid @RequestBody ProductsCreateRequestDTO productsCreateRequestDTO) {
        ProductsResponseDTO productsResponseDTO = productsService.createAProduct(productsCreateRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(productsResponseDTO);
    }


    @PutMapping("/api/users/products/{id}")
    public ResponseEntity<ProductsResponseDTO> updateAProduct(@Valid @RequestBody ProductsUpdateRequestDTO productsUpdateRequestDTO, @PathVariable(value = "id") Integer id) {
        ProductsResponseDTO productsResponseDTO = productsService.updateAProduct(id, productsUpdateRequestDTO);
        return ResponseEntity.ok().body(productsResponseDTO);
    }

    @DeleteMapping("/api/users/products/{id}")
    public ResponseEntity<ProductsResponseDTO> deleteAProduct(@PathVariable(value = "id") Integer id) {
        productsService.deleteAProduct(id);
        return ResponseEntity.noContent().build();
    }


}
