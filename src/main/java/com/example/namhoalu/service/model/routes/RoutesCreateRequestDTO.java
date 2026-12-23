package com.example.namhoalu.service.model.routes;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class RoutesCreateRequestDTO {
    @NotBlank(message = "Tên cung đường không được để trống")
    @Size(max = 250, message = "Tên cung đường tối đa 250 ký tự")
    private String tenCungDuong;

    @NotNull(message = "Cước phí không được để trống")
    @Digits(integer = 16, fraction = 2, message = "Cước phí tối đa 16 chữ số phần nguyên và 2 chữ số thập phân")
    @PositiveOrZero(message = "Cước phí phải >=0")
    private BigDecimal cuocPhi;

    @Digits(integer = 16, fraction = 2, message = "Khoảng cách tối đa 16 chữ số phần nguyên và 2 chữ số thập phân")
    @PositiveOrZero(message = "Khoảng cách phải >=0")
    private BigDecimal khoangCach;

    @Digits(integer = 16, fraction = 2, message = "Tải trọng xe tối đa 16 chữ số phần nguyên và 2 chữ số thập phân")
    @PositiveOrZero(message = "Tải trọng xe phải >=0")
    private BigDecimal taiTrongXe;


}
