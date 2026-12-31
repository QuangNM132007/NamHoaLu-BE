package com.example.namhoalu.service.model.warehouse_slips;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Getter
@Setter
public class WarehouseSlipsSearchRequestDTO {
    private String loai;

    private String maKh;

    private String maKhThue;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private LocalDateTime tuNgay;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private LocalDateTime denNgay;

    private ActiveInactiveStatus status;
}
