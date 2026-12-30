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
@Table(name = "CUNGDUONG")
public class RoutesEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Column(name = "TenCungDuong", nullable = false)
    private String tenCungDuong;

    @Column(name = "CuocPhi", nullable = false)
    private BigDecimal cuocPhi;

    @Column(name = "KhoangCach")
    private BigDecimal khoangCach;

    @Column(name = "TaiTrongXe")
    private BigDecimal taiTrongXe;

    @Column(name = "status", nullable = false)
    @Builder.Default
    @Enumerated(EnumType.STRING)
    private ActiveInactiveStatus status = ActiveInactiveStatus.ACTIVE;

    @OneToMany(mappedBy = "routesEntity")
    private List<WarehouseSlipsEntity> warehouseSlipsEntities;

}
