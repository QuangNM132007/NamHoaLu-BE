package com.example.namhoalu.service.model.Customers;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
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
