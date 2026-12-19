package com.example.namhoalu.service.model.customers;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomersUpdateRequestDTO {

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

    @NotNull(message = "Phải cho biết trạng thái status ACTIVE/INACTIVE của khách hàng này")
    private ActiveInactiveStatus status;
}
