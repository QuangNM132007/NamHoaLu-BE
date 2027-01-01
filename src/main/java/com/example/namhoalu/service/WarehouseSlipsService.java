package com.example.namhoalu.service;

import com.example.namhoalu.service.model.warehouse_slips.InventoryNxtReportResponseDTO;
import com.example.namhoalu.service.model.warehouse_slips.InventoryStockResponseDTO;
import com.example.namhoalu.service.model.warehouse_slips.WarehouseSlipsCreateRequestDTO;
import com.example.namhoalu.service.model.warehouse_slips.WarehouseSlipsResponseDTO;
import com.example.namhoalu.service.model.warehouse_slips.WarehouseSlipsSearchRequestDTO;
import com.example.namhoalu.service.model.warehouse_slips.WarehouseSlipsUpdateRequestDTO;
import com.example.namhoalu.service.model.warehouse_slips.WarehouseSlipsWithDetailsResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;

public interface WarehouseSlipsService {
    Page<WarehouseSlipsResponseDTO> findActiveWarehouseSlipsDynamic(WarehouseSlipsSearchRequestDTO searchRequestDTO, Pageable pageable);

    Page<WarehouseSlipsResponseDTO> findInactiveWarehouseSlipsDynamic(WarehouseSlipsSearchRequestDTO searchRequestDTO, Pageable pageable);

    WarehouseSlipsWithDetailsResponseDTO findAWarehouseSlip(String id);

    WarehouseSlipsWithDetailsResponseDTO createAWarehouseSlip(WarehouseSlipsCreateRequestDTO createRequestDTO);

    WarehouseSlipsWithDetailsResponseDTO updateAWarehouseSlip(String id, WarehouseSlipsUpdateRequestDTO updateRequestDTO);

    void deleteAWarehouseSlip(String id, String lyDoHuy);

    InventoryStockResponseDTO getCurrentStock(String maKhThue, Integer maHangHoa);

    List<InventoryNxtReportResponseDTO> getNxtReport(String maKhThue, LocalDateTime tuNgay, LocalDateTime denNgay);
}
