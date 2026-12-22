package com.example.namhoalu.service.model.business_types;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class BusinessTypesCreateRequestDTO {
    @NotBlank(message = "Mã nghiệp vụ không được để trống")
    @Size(max = 50, message = "Mã nghiệp vụ tối đa 50 ký tự")
    private String maNghiepVu;

    @NotBlank(message = "Tên nghiệp vụ không được để trống")
    @Size(max = 50, message = "Tên nghiệp vụ tối đa 250 ký tự")
    private String tenNghiepVu;

}
