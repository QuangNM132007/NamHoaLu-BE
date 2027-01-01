package com.example.namhoalu.repositories.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "DIEUVAN_CHITIET")
public class DispatchDetailsEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "DieuVanId", nullable = false)
    private DispatchesEntity dispatchesEntity;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "DonHangChiTietId", nullable = false)
    private OrderDetailsEntity orderDetailsEntity;

    @Column(name = "BackupDonHangChiTietId")
    private Integer backupDonHangChiTietId;
}
