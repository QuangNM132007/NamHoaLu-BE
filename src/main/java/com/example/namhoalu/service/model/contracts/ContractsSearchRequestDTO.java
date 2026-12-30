package com.example.namhoalu.service.model.contracts;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
public class ContractsSearchRequestDTO {
    private String soHopDong;
    private LocalDateTime ngay;
    private String maKh;
    private String tenKh;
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
