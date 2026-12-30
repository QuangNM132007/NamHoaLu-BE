package com.example.namhoalu.repositories.entity;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "XE")
public class VehiclesEntity {
    @Id
    @Column(name = "SoXe", nullable = false)
    private String soXe;

    @Column(name = "LoaiXe")
    private String loaiXe;

    @Column(name = "TaiTrong")
    private BigDecimal taiTrong;

    @Column(name = "status", nullable = false)
    @Builder.Default
    @Enumerated(EnumType.STRING)
    private ActiveInactiveStatus status = ActiveInactiveStatus.ACTIVE;

    @OneToMany(mappedBy = "vehiclesEntity")
    private List<WarehouseSlipsEntity> warehouseSlipsEntities;
}
