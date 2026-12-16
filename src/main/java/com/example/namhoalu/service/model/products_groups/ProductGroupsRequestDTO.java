package com.example.namhoalu.service.model.products_groups;

import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductGroupsRequestDTO {
    @Size(max = 250, message = "Tên nhóm hàng hóa không được vượt quá 250 ký tự")
    String tenNhomHangHoa;
}
