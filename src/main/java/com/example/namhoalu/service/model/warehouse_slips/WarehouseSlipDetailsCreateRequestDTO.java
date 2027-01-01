package com.example.namhoalu.service.model.warehouse_slips;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class WarehouseSlipDetailsCreateRequestDTO {

    @NotNull(message = "Mã hàng hóa không được để trống")
    private Integer maHangHoa;

    @NotNull(message = "Số lượng không được để trống")
    @Positive(message = "Số lượng phải lớn hơn 0")
    @Digits(integer = 16, fraction = 2, message = "Số lượng tối đa 16 chữ số phần nguyên và 2 chữ số thập phân")
    private BigDecimal soLuong;

    @DecimalMin(value = "0.00", message = "Khối lượng không được âm")
    @Digits(integer = 16, fraction = 2, message = "Khối lượng tối đa 16 chữ số phần nguyên và 2 chữ số thập phân")
    private BigDecimal khoiLuong;

    @DecimalMin(value = "0.00", message = "Đơn giá không được âm")
    @Digits(integer = 16, fraction = 2, message = "Đơn giá tối đa 16 chữ số phần nguyên và 2 chữ số thập phân")
    private BigDecimal donGia;

    @DecimalMin(value = "0.00", message = "Đơn giá bốc xếp không được âm")
    @Digits(integer = 16, fraction = 2, message = "Đơn giá bốc xếp tối đa 16 chữ số phần nguyên và 2 chữ số thập phân")
    private BigDecimal donGiaBocXep;

    @Size(max = 250, message = "Quy cách tối đa 250 ký tự")
    private String quyCach;

    @Min(value = 0, message = "Số kiện không được âm")
    private Integer soKien;

    private Integer chiTietDonHangId;

    private Integer dieuVanChiTietId;
}
