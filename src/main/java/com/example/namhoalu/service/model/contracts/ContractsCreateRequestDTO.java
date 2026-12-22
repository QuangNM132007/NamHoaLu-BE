package com.example.namhoalu.service.model.contracts;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter

public class ContractsCreateRequestDTO {
    @NotBlank(message = "Số hợp đồng không được để trống")
    private String soHopDong;

    private LocalDateTime ngay;

    @NotBlank(message = "Mã khách hàng không được để trống")
    private String maKh;

    private String noiDung;

    @NotNull(message = "Diện tích không được để trống")
    @Digits(integer = 16, fraction = 2, message = "Diện tích tối đa 16 chữ số phần nguyên và 2 chữ số thập phân")
    @PositiveOrZero(message = "Diện tích phải lớn hơn hoặc bằng 0")
    private BigDecimal dienTich;

    @NotNull(message = "Khối lượng 1 mét vuông không được để trống")
    @Digits(integer = 16, fraction = 2, message = "Khối lượng 1 mét vuông tối đa 16 chữ số phần nguyên và 2 chữ số thập phân")
    @PositiveOrZero(message = "Diện tích phải lớn hơn hoặc bằng 0")
    private BigDecimal khoiLuongMotMetVuong;

    @NotNull(message = "Giá thuê không được để trống")
    @Digits(integer = 16, fraction = 2, message = "Giá thuê tối đa 16 chữ số phần nguyên và 2 chữ số thập phân")
    @PositiveOrZero(message = "Diện tích phải lớn hơn hoặc bằng 0")
    private BigDecimal giaThue;

    @NotNull(message = "Giá thuê vượt 1 mét vuông không được để trống")
    @Digits(integer = 16, fraction = 2, message = "Giá thuê vượt 1 mét vuông tối đa 16 chữ số phần nguyên và 2 chữ số thập phân")
    @PositiveOrZero(message = "Diện tích phải lớn hơn hoặc bằng 0")
    private BigDecimal giaThueVuotMotMetVuong;

    @NotNull(message = "Chi phí nhập không được để trống")
    @Digits(integer = 16, fraction = 2, message = "Chi phí nhập tối đa 16 chữ số phần nguyên và 2 chữ số thập phân")
    @PositiveOrZero(message = "Diện tích phải lớn hơn hoặc bằng 0")
    private BigDecimal chiPhiNhap;

    @NotNull(message = "Chi phí xuất không được để trống")
    @Digits(integer = 16, fraction = 2, message = "Chi phí xuất tối đa 16 chữ số phần nguyên và 2 chữ số thập phân")
    @PositiveOrZero(message = "Diện tích phải lớn hơn hoặc bằng 0")
    private BigDecimal chiPhiXuat;


    private LocalDateTime tuNgay;
    private LocalDateTime denNgay;


    @AssertTrue(message = "Ngày kết thúc không được nhỏ hơn ngày bắt đầu")
    boolean isDateRangeValid() {
        if (tuNgay == null || denNgay == null) {
            return true;
        }
        return !denNgay.isBefore(tuNgay);
    }

//    @AssertTrue(message = "Ngày thanh lý không được nhỏ hơn ngày bắt đầu")
//    boolean isLiquidationDateValid() {
//        if (tuNgay == null || ngayThanhLy == null) {
//            return true;
//        }
//        return tuNgay.isBefore(ngayThanhLy);
//    }
}
