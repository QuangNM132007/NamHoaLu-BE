package com.example.namhoalu.repositories.customs;

import com.example.namhoalu.repositories.entity.OrdersEntity;
import com.example.namhoalu.service.model.orders.OrdersSearchRequestDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface OrdersRepositoryCustom {
    Page<OrdersEntity> findOrdersDynamic(OrdersSearchRequestDTO searchRequestDTO, Pageable pageable);
}
