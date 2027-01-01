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
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "DONHANG")
public class OrdersEntity {

    @Id
    @Column(name = "Id", nullable = false, length = 50)
    private String id;

    @Column(name = "SCT", nullable = false, length = 50)
    private String soChungTu;

    @Column(name = "Ngay", nullable = false)
    private LocalDateTime ngay;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MaKH", nullable = false)
    private CustomersEntity khachHang;

    @Column(name = "NoiNhanHang", length = 250)
    private String noiNhanHang;

    @Column(name = "NgayNhanHang")
    private LocalDateTime ngayNhanHang;

    @Column(name = "NoiDung")
    private String noiDung;

    @Builder.Default
    @Column(name = "IsDaXuLy", nullable = false)
    private boolean isDaXuLy = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "UserId")
    private UsersEntity usersEntity;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(name = "Status", nullable = false, length = 20)
    private ActiveInactiveStatus status = ActiveInactiveStatus.ACTIVE;

    @CreationTimestamp
    @Column(name = "CreatedDate")
    private LocalDateTime createdDate;

    @OneToMany(mappedBy = "ordersEntity")
    private List<OrderDetailsEntity> orderDetailsEntities;
}
