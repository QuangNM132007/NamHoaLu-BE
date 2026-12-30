package com.example.namhoalu.repositories.entity;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "HOPDONGTHUEKHO")
public class ContractsEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Column(name = "So", nullable = false)
    private String soHopDong;

    @Column(name = "Ngay")
    private LocalDateTime ngay;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MaKH", nullable = false)
    private CustomersEntity customersEntity;

    @Column(name = "NoiDung")
    private String noiDung;

    @Column(name = "DienTich", nullable = false)
    private BigDecimal dienTich;

    @Column(name = "KL1MetVuong", nullable = false)
    private BigDecimal khoiLuongMotMetVuong;

    @Column(name = "GiaThue", nullable = false)
    private BigDecimal giaThue;

    @Column(name = "GiaThueVuot1MetVuong", nullable = false)
    private BigDecimal giaThueVuotMotMetVuong;

    @Column(name = "ChiPhiNhap", nullable = false)
    private BigDecimal chiPhiNhap;

    @Column(name = "ChiPhiXuat", nullable = false)
    private BigDecimal chiPhiXuat;

    @Column(name = "TuNgay")
    private LocalDateTime tuNgay;

    @Column(name = "DenNgay")
    private LocalDateTime denNgay;

    @Column(name = "NgayThanhLy")
    private LocalDateTime ngayThanhLy;

    @Builder.Default
    @Column(name = "status", nullable = false)
    @Enumerated(EnumType.STRING)
    private ActiveInactiveStatus status = ActiveInactiveStatus.ACTIVE;

    @OneToMany(mappedBy = "hopDongThueKho")
    private List<WarehouseSlipsEntity> warehouseSlipsEntities;

}
