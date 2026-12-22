package com.example.namhoalu.service.model.routes;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RoutesResponseDTO {
    private Integer id;
    private String tenCungDuong;
    private BigDecimal cuocPhi;
    private BigDecimal khoangCach;
    private BigDecimal taiTrongXe;
    private ActiveInactiveStatus status = ActiveInactiveStatus.ACTIVE;
}
