package com.example.namhoalu.api.users;

import com.example.namhoalu.service.WarehouseSlipsService;
import com.example.namhoalu.service.model.warehouse_slips.WarehouseSlipsResponseDTO;
import com.example.namhoalu.service.model.warehouse_slips.WarehouseSlipsSearchRequestDTO;
import com.example.namhoalu.service.model.warehouse_slips.WarehouseSlipsWithDetailsResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WarehouseSlipsApi {

    @Autowired
    private WarehouseSlipsService warehouseSlipsService;

    @GetMapping("/api/users/warehouse-slips")
    public ResponseEntity<Page<WarehouseSlipsResponseDTO>> findActiveWarehouseSlipsDynamic(
            WarehouseSlipsSearchRequestDTO searchRequestDTO,
            @PageableDefault(page = 0, size = 10, sort = "ngay", direction = Sort.Direction.DESC) Pageable pageable) {
        Page<WarehouseSlipsResponseDTO> result = warehouseSlipsService.findActiveWarehouseSlipsDynamic(searchRequestDTO, pageable);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/api/users/warehouse-slips/inactive")
    public ResponseEntity<Page<WarehouseSlipsResponseDTO>> findInactiveWarehouseSlipsDynamic(
            WarehouseSlipsSearchRequestDTO searchRequestDTO,
            @PageableDefault(page = 0, size = 10, sort = "ngay", direction = Sort.Direction.DESC) Pageable pageable) {
        Page<WarehouseSlipsResponseDTO> result = warehouseSlipsService.findInactiveWarehouseSlipsDynamic(searchRequestDTO, pageable);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/api/users/warehouse-slips/{id}")
    public ResponseEntity<WarehouseSlipsWithDetailsResponseDTO> findAWarehouseSlip(@PathVariable(value = "id") String id) {
        WarehouseSlipsWithDetailsResponseDTO result = warehouseSlipsService.findAWarehouseSlip(id);
        return ResponseEntity.ok(result);
    }
}
