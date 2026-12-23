package com.example.namhoalu.service.model.routes;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class RoutesSearchRequestDTO {
    private String tenCungDuong;
    private BigDecimal cuocPhi;
    private BigDecimal khoangCach;
    private BigDecimal taiTrongXe;
    private ActiveInactiveStatus status;
}
