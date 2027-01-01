package com.example.namhoalu.repositories.entity;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "NHAPXUAT")
public class WarehouseSlipsEntity {
    @Id
    @Column(name = "Id", nullable = false)
    private String id;

    @Column(name = "SCT")
    private String soChungTu;

    @Column(name = "Loai", nullable = false)
    private String loai;

    @Column(name = "Ngay", nullable = false)
    private LocalDateTime ngay;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MaKHThue", nullable = false)
    private CustomersEntity khachHangThue;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MaKH", nullable = true)
    private CustomersEntity khachHang;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MaHDThueKho", nullable = false)
    private ContractsEntity hopDongThueKho;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MaNghiepVu", nullable = false)
    private BusinessTypesEntity businessTypesEntity;

    @Column(name = "NoiNhanHang")
    private String noiNhanHang;

    @Column(name = "NoiDung")
    private String noiDung;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "SoXe")
    private VehiclesEntity vehiclesEntity;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CungDuongId")
    private RoutesEntity routesEntity;

    @Column(name = "CuocPhi")
    private BigDecimal cuocPhi;

    @Column(name = "GiaoThang")
    @Builder.Default
    private boolean isGiaoThang = false;

    @Column(name = "IsKhoDaXacNhan")
    @Builder.Default
    private boolean isKhoDaXacNhan = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "DonHangId")
    private OrdersEntity ordersEntity;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "DieuVanId")
    private DispatchesEntity dispatchesEntity;

    @Column(name = "LyDoHuy")
    private String lyDoHuy;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(name = "Status", nullable = false)
    private ActiveInactiveStatus status = ActiveInactiveStatus.ACTIVE;

    @Column(name = "CreatedDate")
    @CreationTimestamp
    private LocalDateTime createdDate;

    @Version
    @Column(name = "Version", nullable = false)
    private Long version;

    @OneToMany(mappedBy = "warehouseSlipsEntity")
    private List<WarehouseSlipDetailsEntity> warehouseSlipDetailsEntities;
}
