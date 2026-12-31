package com.example.namhoalu.repositories.customs;

import com.example.namhoalu.repositories.entity.WarehouseSlipsEntity;
import com.example.namhoalu.service.model.warehouse_slips.WarehouseSlipsSearchRequestDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface WarehouseSlipsRepositoryCustom {
    Page<WarehouseSlipsEntity> findWarehouseSlipsDynamic(WarehouseSlipsSearchRequestDTO searchRequestDTO, Pageable pageable);
}
