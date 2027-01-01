package com.example.namhoalu.repositories.entity;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "NHAPXUAT_CHITIET")
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class WarehouseSlipDetailsEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "NhapXuatId", nullable = false)
    private WarehouseSlipsEntity warehouseSlipsEntity;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MaHH", nullable = false)
    private ProductsEntity productsEntity;

    @Column(name = "SL", nullable = false)
    private BigDecimal soLuong;

    @Column(name = "KL", nullable = true)
    private BigDecimal khoiLuong;

    @Column(name = "DG")
    private BigDecimal donGia;

    @Column(name = "DGBX")
    private BigDecimal donGiaBocXep;

    @Column(name = "QuyCach")
    private String quyCach;

    @Column(name = "SoKien")
    private Integer soKien;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ChiTietDonHangId")
    private OrderDetailsEntity orderDetailsEntity;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "DieuVanChiTietId")
    private DispatchDetailsEntity dispatchDetailsEntity;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(name = "Status", nullable = false)
    private ActiveInactiveStatus status = ActiveInactiveStatus.ACTIVE;

    @Column(name = "CreatedDate", nullable = false)
    @CreationTimestamp
    private LocalDateTime createdDate;
}
