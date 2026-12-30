package com.example.namhoalu.service.model.products_groups;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductGroupsSearchRequestDTO {

    private String tenNhomHangHoa;
    private ActiveInactiveStatus status;
}
