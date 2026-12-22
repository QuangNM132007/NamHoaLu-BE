package com.example.namhoalu.repositories.entity;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "NGHIEPVU")
public class BusinessTypesEntity {
    @Id
    @Column(name = "MaNghiepVu")
    private String maNghiepVu;

    @Column(name = "TenNghiepVu")
    private String tenNghiepVu;

    @Column(name = "status")
    @Builder.Default
    @Enumerated(EnumType.STRING)
    private ActiveInactiveStatus status = ActiveInactiveStatus.ACTIVE;
}
