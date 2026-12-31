package com.example.namhoalu.service.model.warehouse_slips;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class WarehouseSlipDetailsResponseDTO {
    private Integer id;
    private Integer maHangHoa;
    private String tenHangHoa;
    private BigDecimal soLuong;
    private BigDecimal khoiLuong;
    private BigDecimal donGia;
    private BigDecimal donGiaBocXep;
    private String quyCach;
    private Integer soKien;
    private Integer chiTietDonHangId;
    private Integer dieuVanChiTietId;
    private ActiveInactiveStatus status;
    private LocalDateTime createdDate;

}
