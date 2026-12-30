package com.example.namhoalu.service.model.products_groups;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductGroupsResponseDTO {
    private Integer maNhomHangHoa;
    private String tenNhomHangHoa;
    private ActiveInactiveStatus status;
}
