package com.example.namhoalu.service.model.customers;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomersSearchRequestDTO {
    private String maKh;
    private String tenKh;
    private String diaChi;
    private String mst;
    private String dienThoai;
    private String daiDien;
    private String cccd;
    private ActiveInactiveStatus status;

}
