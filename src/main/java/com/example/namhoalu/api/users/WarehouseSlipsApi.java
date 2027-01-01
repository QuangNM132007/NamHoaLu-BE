package com.example.namhoalu.api.users;

import com.example.namhoalu.service.WarehouseSlipsService;
import com.example.namhoalu.service.model.warehouse_slips.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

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

    @PostMapping("/api/users/warehouse-slips")
    public ResponseEntity<WarehouseSlipsWithDetailsResponseDTO> createAWarehouseSlip(@Valid @RequestBody WarehouseSlipsCreateRequestDTO createRequestDTO) {
        WarehouseSlipsWithDetailsResponseDTO result = warehouseSlipsService.createAWarehouseSlip(createRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

    @PutMapping("/api/users/warehouse-slips/{id}")
    public ResponseEntity<WarehouseSlipsWithDetailsResponseDTO> updateAWarehouseSlip(
            @PathVariable(value = "id") String id,
            @Valid @RequestBody WarehouseSlipsUpdateRequestDTO updateRequestDTO) {
        WarehouseSlipsWithDetailsResponseDTO result = warehouseSlipsService.updateAWarehouseSlip(id, updateRequestDTO);
        return ResponseEntity.ok(result);
    }

    @DeleteMapping("/api/users/warehouse-slips/{id}")
    public ResponseEntity<Void> deleteAWarehouseSlip(
            @PathVariable(value = "id") String id,
            @RequestBody String lyDoHuy) {
        warehouseSlipsService.deleteAWarehouseSlip(id, lyDoHuy);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/api/users/inventory/stock")
    public ResponseEntity<InventoryStockResponseDTO> getCurrentStock(
            @RequestParam(value = "maKhThue") String maKhThue,
            @RequestParam(value = "maHangHoa") Integer maHangHoa) {
        InventoryStockResponseDTO result = warehouseSlipsService.getCurrentStock(maKhThue, maHangHoa);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/api/users/reports/nxt")
    public ResponseEntity<List<InventoryNxtReportResponseDTO>> getNxtReport(
            @RequestParam(value = "maKhThue") String maKhThue,
            @RequestParam(value = "tuNgay") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime tuNgay,
            @RequestParam(value = "denNgay") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime denNgay) {
        List<InventoryNxtReportResponseDTO> result = warehouseSlipsService.getNxtReport(maKhThue, tuNgay, denNgay);
        return ResponseEntity.ok(result);
    }
}
