package com.example.namhoalu.service;

import com.example.namhoalu.service.model.orders.OrdersResponseDTO;
import com.example.namhoalu.service.model.orders.OrdersSearchRequestDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface OrdersService {
    Page<OrdersResponseDTO> findActiveOrdersDynamic(OrdersSearchRequestDTO searchRequestDTO, Pageable pageable);

    Page<OrdersResponseDTO> findInactiveOrdersDynamic(OrdersSearchRequestDTO searchRequestDTO, Pageable pageable);
}
