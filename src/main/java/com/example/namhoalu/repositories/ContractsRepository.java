package com.example.namhoalu.repositories;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import com.example.namhoalu.repositories.customs.ContractsRepositoryCustom;
import com.example.namhoalu.repositories.entity.ContractsEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ContractsRepository extends JpaRepository<ContractsEntity, Integer>, ContractsRepositoryCustom {
    List<ContractsEntity> findByStatus(ActiveInactiveStatus activeInactiveStatus);

    boolean existsBySoHopDong(String soHopDongKhac);

    Page<ContractsEntity> findByNgayThanhLyNotNull(Pageable pageable);

}
