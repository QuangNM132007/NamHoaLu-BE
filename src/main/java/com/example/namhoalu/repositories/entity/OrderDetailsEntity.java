package com.example.namhoalu.repositories.entity;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "DONHANG_CHITIET")
public class OrderDetailsEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "DonHangId", nullable = false)
    private OrdersEntity ordersEntity;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MaHH", nullable = false)
    private ProductsEntity productsEntity;

    @Column(name = "SL", nullable = false, precision = 18, scale = 2)
    private BigDecimal soLuong;

    @Builder.Default
    @Column(name = "SLTonKho", nullable = false, precision = 18, scale = 2)
    private BigDecimal soLuongTonKho = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "SLDonChuaGiao", nullable = false, precision = 18, scale = 2)
    private BigDecimal soLuongDonChuaGiao = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "SLCanMuaChuaNhap", nullable = false, precision = 18, scale = 2)
    private BigDecimal soLuongCanMuaChuaNhap = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "SLCanMua", nullable = false, precision = 18, scale = 2)
    private BigDecimal soLuongCanMua = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "SLLayTuKho", nullable = false, precision = 18, scale = 2)
    private BigDecimal soLuongLayTuKho = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "SLLayTuNCC", nullable = false, precision = 18, scale = 2)
    private BigDecimal soLuongLayTuNcc = BigDecimal.ZERO;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MaNCC")
    private CustomersEntity nhaCungCap;

    @Builder.Default
    @Column(name = "DGBX", nullable = false, precision = 18, scale = 2)
    private BigDecimal donGiaBocXep = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "GiaBan", nullable = false, precision = 18, scale = 2)
    private BigDecimal giaBan = BigDecimal.ZERO;

    @Builder.Default
    @Column(name = "GiaMua", nullable = false, precision = 18, scale = 2)
    private BigDecimal giaMua = BigDecimal.ZERO;

    @Column(name = "LyDoHuy")
    private String lyDoHuy;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(name = "Status", nullable = false, length = 20)
    private ActiveInactiveStatus status = ActiveInactiveStatus.ACTIVE;
}
