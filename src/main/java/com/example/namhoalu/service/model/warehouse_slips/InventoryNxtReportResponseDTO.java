package com.example.namhoalu.service.model.warehouse_slips;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InventoryNxtReportResponseDTO {
    private Integer maHangHoa;
    private String tenHangHoa;
    private String donViTinh;

    private BigDecimal tonDauKy;
    private BigDecimal nhapTrongKy;
    private BigDecimal xuatTrongKy;
    private BigDecimal tonCuoiKy;
}
