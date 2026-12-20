package com.example.namhoalu.service.model.products_groups;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductGroupsUpdateRequestDTO {
    @NotBlank(message = "Tên nhóm hàng hóa không được để trống")
    @Size(max = 250, message = "Tên nhóm hàng hóa không được vượt quá 250 ký tự")
    private String tenNhomHangHoa;


}
