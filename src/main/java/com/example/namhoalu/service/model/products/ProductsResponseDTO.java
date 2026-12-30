package com.example.namhoalu.service.model.products;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductsResponseDTO {
    private Integer maHangHoa;
    private String tenHangHoa;
    private String donViTinh;
    private BigDecimal dai;
    private BigDecimal rong;
    private BigDecimal cao;
    private BigDecimal khoiLuong;
    private BigDecimal gia;
    private Integer maNhomHangHoa;
    private String tenNhomHangHoa;
    private ActiveInactiveStatus status;
}
