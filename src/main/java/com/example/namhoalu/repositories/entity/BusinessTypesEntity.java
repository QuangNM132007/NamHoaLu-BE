package com.example.namhoalu.repositories.entity;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "NGHIEPVU")
public class BusinessTypesEntity {
    @Id
    @Column(name = "MaNghiepVu", nullable = false)
    private String maNghiepVu;

    @Column(name = "TenNghiepVu", nullable = false)
    private String tenNghiepVu;

    @Column(name = "status", nullable = false)
    @Builder.Default
    @Enumerated(EnumType.STRING)
    private ActiveInactiveStatus status = ActiveInactiveStatus.ACTIVE;

    @OneToMany(mappedBy = "businessTypesEntity")
    private List<WarehouseSlipsEntity> warehouseSlipsEntities;
}
