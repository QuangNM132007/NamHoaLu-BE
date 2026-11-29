package com.example.namhoalu.service.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CustomersRequestDTO {

    @NotBlank(message = "Mã khách hàng không được để trống")
    @Size(max = 10, message = "Mã khách hàng tối đa 10 ký tự")
    private String maKh;

    @NotBlank(message = "Tên khách hàng không được để trống")
    @Size(max = 150, message = "Tên khách hàng tối đa 150 ký tự")
    private String tenKh;

    @Size(max = 150, message = "Địa chỉ tối đa 150 ký tự")
    private String diaChi;

    @Size(max = 20, message = "Mã số thuế tối đa 20 ký tự")
    private String mst;

    @Size(max = 50, message = "Số điện thoại tối đa 50 ký tự")
    private String dienThoai;

    @Size(max = 50, message = "Đại diện tối đa 50 ký tự")
    private String daiDien;

    @Size(max = 20, message = "CCCD tối đa 20 ký tự")
    private String cccd;

    @NotNull(message = "Ngày khởi tạo không được để trống")
    private LocalDateTime createdDate;
}
