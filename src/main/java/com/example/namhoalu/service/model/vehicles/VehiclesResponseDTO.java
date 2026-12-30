package com.example.namhoalu.service.model.vehicles;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VehiclesResponseDTO {
    private String soXe;
    private String loaiXe;
    private BigDecimal taiTrong;
    private ActiveInactiveStatus status;
}
