package com.example.namhoalu.repositories;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import com.example.namhoalu.repositories.customs.CustomersRepositoryCustom;
import com.example.namhoalu.repositories.entity.CustomersEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomersRepository extends JpaRepository<CustomersEntity, String>, CustomersRepositoryCustom {

    CustomersEntity findByMaKhAndStatus(String maKh, ActiveInactiveStatus activeInactiveStatus);
}
