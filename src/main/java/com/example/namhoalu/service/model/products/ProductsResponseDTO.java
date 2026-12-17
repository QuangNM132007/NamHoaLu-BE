package com.example.namhoalu.service.model.products;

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
}
