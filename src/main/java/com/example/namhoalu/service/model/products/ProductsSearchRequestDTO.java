package com.example.namhoalu.service.model.products;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import jakarta.validation.constraints.Digits;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ProductsSearchRequestDTO {

    private String tenHangHoa;

    private String donViTinh;

    @Digits(integer = 16, fraction = 2, message = "Chiều dài tối đa 16 chữ số phần nguyên và 2 chữ số thập phân")
    private BigDecimal dai;

    @Digits(integer = 16, fraction = 2, message = "Chiều dài tối đa 16 chữ số phần nguyên và 2 chữ số thập phân")
    private BigDecimal rong;

    @Digits(integer = 16, fraction = 2, message = "Chiều dài tối đa 16 chữ số phần nguyên và 2 chữ số thập phân")
    private BigDecimal cao;

    @Digits(integer = 16, fraction = 2, message = "Chiều dài tối đa 16 chữ số phần nguyên và 2 chữ số thập phân")
    private BigDecimal khoiLuong;

    @Digits(integer = 16, fraction = 2, message = "Chiều dài tối đa 16 chữ số phần nguyên và 2 chữ số thập phân")
    private BigDecimal gia;

    private String tenNhomHangHoa;

    private ActiveInactiveStatus status;

}
