package com.example.namhoalu.service.model.warehouse_slips;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class WarehouseSlipsWithDetailsResponseDTO {
    private String id;
    private String soChungTu;
    private String loai;
    private LocalDateTime ngay;
    private String maKhThue;
    private String tenKhThue;

    private String maKh;
    private String tenKh;

    private Integer maHdThueKho;
    private String soHopDong;

    private String maNghiepVu;
    private String tenNghiepVu;

    private String noiNhanHang;
    private String noiDung;


    private String soXe;
    private Integer cungDuongId;
    private String tenCungDuong;
    private BigDecimal cuocPhi;

    private boolean isGiaoThang;
    private boolean isKhoDaXacNhan;

    private String donHangId;
    private String dieuVanId;
    private String lyDoHuy;

    private ActiveInactiveStatus status;
    private LocalDateTime createdDate;
    private Long version;

    private List<WarehouseSlipDetailsResponseDTO> warehouseSlipDetailsResponseDTOS;

}
