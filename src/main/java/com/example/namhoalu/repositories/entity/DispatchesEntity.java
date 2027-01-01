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
@Table(name = "DIEUVAN")
public class DispatchesEntity {

    @Id
    @Column(name = "Id", nullable = false, length = 50)
    private String id;

    @Column(name = "SCT", nullable = false, length = 50)
    private String soChungTu;

    @Column(name = "Ngay", nullable = false)
    private LocalDateTime ngay;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MaNVGH1")
    private CustomersEntity nhanVienGiaoHang1;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MaNVGH2")
    private CustomersEntity nhanVienGiaoHang2;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "SoXe")
    private VehiclesEntity vehiclesEntity;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TaiXe")
    private CustomersEntity taiXe;

    @Column(name = "LoTrinh", length = 250)
    private String loTrinh;

    @Column(name = "NoiDung")
    private String noiDung;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CungDuongId")
    private RoutesEntity routesEntity;

    @Builder.Default
    @Column(name = "CuocPhi", nullable = false, precision = 18, scale = 2)
    private BigDecimal cuocPhi = BigDecimal.ZERO;

    @Column(name = "GhiChu")
    private String ghiChu;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MaKHThueVC")
    private CustomersEntity khachHangThueVanChuyen;

    @Column(name = "LyDoHuy")
    private String lyDoHuy;

    @Builder.Default
    @Column(name = "HuyLuonDonHang", nullable = false)
    private boolean huyLuonDonHang = false;

    @Builder.Default
    @Column(name = "KhongGiaoHang", nullable = false)
    private boolean khongGiaoHang = false;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(name = "Status", nullable = false, length = 20)
    private ActiveInactiveStatus status = ActiveInactiveStatus.ACTIVE;

    @CreationTimestamp
    @Column(name = "CreatedDate")
    private LocalDateTime createdDate;

    @OneToMany(mappedBy = "dispatchesEntity")
    private List<DispatchDetailsEntity> dispatchDetailsEntities;
}
