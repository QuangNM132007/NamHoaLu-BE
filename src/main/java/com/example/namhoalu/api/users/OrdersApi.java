package com.example.namhoalu.api.users;

import com.example.namhoalu.service.OrdersService;
import com.example.namhoalu.service.model.orders.OrdersResponseDTO;
import com.example.namhoalu.service.model.orders.OrdersSearchRequestDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrdersApi {

    @Autowired
    private OrdersService ordersService;

    @GetMapping("/api/users/orders")
    public ResponseEntity<Page<OrdersResponseDTO>> findActiveOrdersDynamic(
            OrdersSearchRequestDTO searchRequestDTO,
            @PageableDefault(page = 0, size = 10, sort = "ngay", direction = Sort.Direction.DESC) Pageable pageable) {
        Page<OrdersResponseDTO> result = ordersService.findActiveOrdersDynamic(searchRequestDTO, pageable);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/api/users/orders/inactive")
    public ResponseEntity<Page<OrdersResponseDTO>> findInactiveOrdersDynamic(
            OrdersSearchRequestDTO searchRequestDTO,
            @PageableDefault(page = 0, size = 10, sort = "ngay", direction = Sort.Direction.DESC) Pageable pageable) {
        Page<OrdersResponseDTO> result = ordersService.findInactiveOrdersDynamic(searchRequestDTO, pageable);
        return ResponseEntity.ok(result);
    }
}
