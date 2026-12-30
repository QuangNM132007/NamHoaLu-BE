package com.example.namhoalu.service.model.contracts;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContractsResponseDTO {
    private Integer id;
    private String soHopDong;
    private LocalDateTime ngay;
    private String maKh;
    private String tenKh;
    private String noiDung;
    private BigDecimal dienTich;
    private BigDecimal khoiLuongMotMetVuong;
    private BigDecimal giaThue;
    private BigDecimal giaThueVuotMotMetVuong;
    private BigDecimal chiPhiNhap;
    private BigDecimal chiPhiXuat;
    private LocalDateTime tuNgay;
    private LocalDateTime denNgay;
    private LocalDateTime ngayThanhLy;
    private ActiveInactiveStatus status;

}
