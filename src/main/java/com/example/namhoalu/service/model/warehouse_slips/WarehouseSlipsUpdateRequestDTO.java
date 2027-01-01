package com.example.namhoalu.service.model.warehouse_slips;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
public class WarehouseSlipsUpdateRequestDTO {

    @Size(max = 50, message = "Số chứng từ tối đa 50 ký tự")
    private String soChungTu;

    @NotBlank(message = "Loại phiếu không được để trống")
    @Pattern(regexp = "^[NnXx]$", message = "Loại phiếu chỉ được phép là 'N' (Nhập) hoặc 'X' (Xuất)")
    private String loai;

    @NotNull(message = "Ngày lập phiếu không được để trống")
    private LocalDateTime ngay;

    @NotBlank(message = "Mã khách hàng thuê kho không được để trống")
    @Size(max = 10, message = "Mã khách hàng thuê kho tối đa 10 ký tự")
    private String maKhThue;

    @Size(max = 10, message = "Mã khách hàng đối tác tối đa 10 ký tự")
    private String maKh;

    @NotNull(message = "Mã hợp đồng thuê kho không được để trống")
    private Integer maHdThueKho;

    @NotBlank(message = "Mã nghiệp vụ không được để trống")
    @Size(max = 50, message = "Mã nghiệp vụ tối đa 50 ký tự")
    private String maNghiepVu;

    @Size(max = 250, message = "Nơi nhận hàng tối đa 250 ký tự")
    private String noiNhanHang;

    private String noiDung;

    @Size(max = 50, message = "Số xe tối đa 50 ký tự")
    private String soXe;

    private Integer cungDuongId;

    @DecimalMin(value = "0.00", message = "Cước phí không được âm")
    @Digits(integer = 16, fraction = 2, message = "Cước phí tối đa 16 chữ số phần nguyên và 2 chữ số thập phân")
    private BigDecimal cuocPhi;

    private boolean isGiaoThang;

    private boolean isKhoDaXacNhan;

    @Size(max = 50, message = "Mã đơn hàng tối đa 50 ký tự")
    private String donHangId;

    @Size(max = 50, message = "Mã điều vận tối đa 50 ký tự")
    private String dieuVanId;

    @NotNull(message = "Version không được để trống")
    private Long version;

    @NotEmpty(message = "Phiếu phải có ít nhất 1 dòng chi tiết hàng hóa")
    @Valid
    private List<WarehouseSlipDetailsCreateRequestDTO> details;
}
