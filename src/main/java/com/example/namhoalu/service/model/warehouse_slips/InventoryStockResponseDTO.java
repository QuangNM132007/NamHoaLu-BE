package com.example.namhoalu.service.model.warehouse_slips;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InventoryStockResponseDTO {
    private String maKhThue;
    private String tenKhThue;
    private Integer maHangHoa;
    private String tenHangHoa;
    private String donViTinh;
    private BigDecimal soLuongTon;
}
