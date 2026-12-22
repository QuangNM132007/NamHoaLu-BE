package com.example.namhoalu.service.model.business_types;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class BusinessTypesResponseDTO {
    private String maNghiepVu;
    private String tenNghiepVu;
    private ActiveInactiveStatus activeInactiveStatus;
}
