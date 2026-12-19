package com.example.namhoalu.service.model.products;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ProductsUpdateRequestDTO {
    @Size(max = 250, message = "Tên hàng hóa tối đa 250 ký tự")
    @NotBlank(message = "Tên hàng hóa không được để trống")
    private String tenHangHoa;

    @Size(max = 250, message = "Đơn vị tính tối đa 250 ký tự")
    private String donViTinh;

    @Digits(integer = 16, fraction = 2, message = "Chiều dài tối đa 16 chữ số phần nguyên và 2 chữ số thập phân")
    private BigDecimal dai;

    @Digits(integer = 16, fraction = 2, message = "Chiều rộng tối đa 16 chữ số phần nguyên và 2 chữ số thập phân")
    private BigDecimal rong;

    @Digits(integer = 16, fraction = 2, message = "Chiều cao tối đa 16 chữ số phần nguyên và 2 chữ số thập phân")
    private BigDecimal cao;

    @Digits(integer = 16, fraction = 2, message = "Khối lượng tối đa 16 chữ số phần nguyên và 2 chữ số thập phân")
    private BigDecimal khoiLuong;

    @Digits(integer = 16, fraction = 2, message = "Giá tối đa 16 chữ số phần nguyên và 2 chữ số thập phân")
    private BigDecimal gia;

    @NotNull(message = "Mã nhóm hàng hóa không được để trống")
    private Integer maNhomHangHoa;

    @NotNull(message = "Phải cho biết trạng thái status ACTIVE/INACTIVE của hàng hóa này")
    private ActiveInactiveStatus status;
}
