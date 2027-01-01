package com.example.namhoalu.service.model.orders;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrdersResponseDTO {
    private String id;
    private String soChungTu;
    private LocalDateTime ngay;

    private String maKh;
    private String tenKh;

    private String noiNhanHang;
    private LocalDateTime ngayNhanHang;
    private String noiDung;

    private boolean isDaXuLy;

    private Integer userId;
    private String username;

    private ActiveInactiveStatus status;
    private LocalDateTime createdDate;
}
