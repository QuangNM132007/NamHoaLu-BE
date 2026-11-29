package com.example.namhoalu.service.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class CustomersResponseDTO {
    private String maKh;
    private String tenKh;
    private String diaChi;
    private String mst;
    private String dienThoai;
    private String daiDien;
    private String cccd;
    private LocalDateTime createdDate;
}
