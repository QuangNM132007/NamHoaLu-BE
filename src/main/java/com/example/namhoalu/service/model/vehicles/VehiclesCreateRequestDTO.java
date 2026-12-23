package com.example.namhoalu.service.model.vehicles;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class VehiclesCreateRequestDTO {
    @NotBlank(message = "Số xe không được để trống")
    @Size(max = 50, message = "Số xe không được vượt quá 50 ký tự")
    private String soXe;

    @Size(max = 250, message = "Loại xe không được vượt quá 250 ký tự")
    private String loaiXe;

    @Digits(integer = 16, fraction = 2, message = "Tải trọng xe tối đa 16 chữ số phần nguyên và 2 chữ số thập phân")
    @PositiveOrZero(message = "Tải trọng xe phải >=0")
    private BigDecimal taiTrong;
}
