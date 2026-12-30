package com.example.namhoalu.repositories;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import com.example.namhoalu.repositories.customs.BusinessTypesRepositoryCustom;
import com.example.namhoalu.repositories.entity.BusinessTypesEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BusinessTypesRepository extends JpaRepository<BusinessTypesEntity, String>, BusinessTypesRepositoryCustom {
    Optional<BusinessTypesEntity> findByMaNghiepVuAndStatus(String maNghiepVu, ActiveInactiveStatus activeInactiveStatus);
}
