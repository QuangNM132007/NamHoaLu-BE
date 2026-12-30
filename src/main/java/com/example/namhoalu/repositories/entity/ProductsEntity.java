package com.example.namhoalu.repositories.entity;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "HANGHOA")
public class ProductsEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MaHangHoa")
    private Integer maHangHoa;

    @Column(name = "TenHH", nullable = false)
    private String tenHangHoa;

    @Column(name = "dvt")
    private String donViTinh;

    @Column(name = "Dai", precision = 18, scale = 2)
    private BigDecimal dai;

    @Column(name = "Rong", precision = 18, scale = 2)
    private BigDecimal rong;

    @Column(name = "Cao", precision = 18, scale = 2)
    private BigDecimal cao;

    @Column(name = "KhoiLuong", precision = 18, scale = 2)
    private BigDecimal khoiLuong;

    @Column(name = "Gia", precision = 18, scale = 2)
    private BigDecimal gia;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MaNhomHangHoa")
    private ProductGroupsEntity productGroupsEntity;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private ActiveInactiveStatus status = ActiveInactiveStatus.ACTIVE;

    @OneToMany(mappedBy = "productsEntity")
    private List<WarehouseSlipDetailsEntity> warehouseSlipDetailsEntities;
}
