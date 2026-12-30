package com.example.namhoalu.repositories.entity;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@Builder
@Table(name = "KHACHHANG")
@NoArgsConstructor
@AllArgsConstructor
public class CustomersEntity {

    @Id
    @Column(name = "MaKH", length = 10, nullable = false)
    private String maKh;

    @Column(name = "TenKH", length = 150, nullable = false)
    private String tenKh;

    @Column(name = "DiaChi", length = 150)
    private String diaChi;

    @Column(name = "MST", length = 20)
    private String mst;

    @Column(name = "DienThoai", length = 50)
    private String dienThoai;

    @Column(name = "DaiDien", length = 50)
    private String daiDien;

    @Column(name = "CCCD", length = 20)
    private String cccd;

    @CreationTimestamp
    @Column(name = "CreatedDate", nullable = false)
    private LocalDateTime createdDate;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private ActiveInactiveStatus status = ActiveInactiveStatus.ACTIVE;

    @OneToMany(mappedBy = "customersEntity")
    private List<ContractsEntity> contractsEntities;

    @OneToMany(mappedBy = "khachHangThue")
    private List<WarehouseSlipsEntity> warehouseSlipsEntitiesKhachHangThue;

    @OneToMany(mappedBy = "khachHang")
    private List<WarehouseSlipsEntity> warehouseSlipsEntitiesKhachHang;
}