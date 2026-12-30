package com.example.namhoalu.repositories.entity;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "NHOMHANGHOA")
public class ProductGroupsEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MaNhomHangHoa")
    private Integer maNhomHangHoa;

    @Column(name = "TenNhomHangHoa")
    private String tenNhomHangHoa;

    @OneToMany(mappedBy = "productGroupsEntity")
    private List<ProductsEntity> productsEntities;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private ActiveInactiveStatus status = ActiveInactiveStatus.ACTIVE;

}
