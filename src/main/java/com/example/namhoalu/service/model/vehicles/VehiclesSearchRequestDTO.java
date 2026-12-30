package com.example.namhoalu.service.model.vehicles;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class VehiclesSearchRequestDTO {
    private String soXe;
    private String loaiXe;
    private BigDecimal taiTrong;
    private ActiveInactiveStatus status;
}
