package com.example.namhoalu.service.model.business_types;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BusinessTypesSearchRequestDTO {
    private String maNghiepVu;
    private String tenNghiepVu;
    private ActiveInactiveStatus activeInactiveStatus;
}
