package com.example.namhoalu.service;

import com.example.namhoalu.service.model.warehouse_slips.WarehouseSlipsResponseDTO;
import com.example.namhoalu.service.model.warehouse_slips.WarehouseSlipsSearchRequestDTO;
import com.example.namhoalu.service.model.warehouse_slips.WarehouseSlipsWithDetailsResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface WarehouseSlipsService {
    Page<WarehouseSlipsResponseDTO> findActiveWarehouseSlipsDynamic(WarehouseSlipsSearchRequestDTO searchRequestDTO, Pageable pageable);

    Page<WarehouseSlipsResponseDTO> findInactiveWarehouseSlipsDynamic(WarehouseSlipsSearchRequestDTO searchRequestDTO, Pageable pageable);

    WarehouseSlipsWithDetailsResponseDTO findAWarehouseSlip(String id);
}
