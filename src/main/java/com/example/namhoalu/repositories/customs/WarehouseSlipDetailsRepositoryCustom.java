package com.example.namhoalu.repositories.customs;

import com.example.namhoalu.service.model.warehouse_slips.InventoryNxtReportResponseDTO;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface WarehouseSlipDetailsRepositoryCustom {
    BigDecimal calculateCurrentStock(String maKhThue, Integer maHangHoa);

    BigDecimal calculateCurrentStockExcludingSlip(String maKhThue, Integer maHangHoa, String excludeSlipId);

    List<InventoryNxtReportResponseDTO> getNxtReport(String maKhThue, LocalDateTime tuNgay, LocalDateTime denNgay);
}
