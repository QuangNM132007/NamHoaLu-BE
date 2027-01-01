package com.example.namhoalu.service.impl;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import com.example.namhoalu.globalexception.CustomsException.BadRequestException;
import com.example.namhoalu.repositories.OrdersRepository;
import com.example.namhoalu.repositories.entity.OrdersEntity;
import com.example.namhoalu.service.OrdersService;
import com.example.namhoalu.service.model.orders.OrdersResponseDTO;
import com.example.namhoalu.service.model.orders.OrdersSearchRequestDTO;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class OrdersServiceImpl implements OrdersService {

    @Autowired
    private OrdersRepository ordersRepository;

    private OrdersResponseDTO fromOrdersEntityToResponseDTO(OrdersEntity entity) {
        return OrdersResponseDTO.builder()
                .id(entity.getId())
                .soChungTu(entity.getSoChungTu())
                .ngay(entity.getNgay())
                .maKh(entity.getKhachHang() != null ? entity.getKhachHang().getMaKh() : null)
                .tenKh(entity.getKhachHang() != null ? entity.getKhachHang().getTenKh() : null)
                .noiNhanHang(entity.getNoiNhanHang())
                .ngayNhanHang(entity.getNgayNhanHang())
                .noiDung(entity.getNoiDung())
                .isDaXuLy(entity.isDaXuLy())
                .userId(entity.getUsersEntity() != null ? entity.getUsersEntity().getId() : null)
                .username(entity.getUsersEntity() != null ? entity.getUsersEntity().getUsername() : null)
                .status(entity.getStatus())
                .createdDate(entity.getCreatedDate())
                .build();
    }

    private void validateSearchRequest(OrdersSearchRequestDTO searchRequestDTO) {
        if (searchRequestDTO.getTuNgay() != null && searchRequestDTO.getDenNgay() != null
                && searchRequestDTO.getDenNgay().isBefore(searchRequestDTO.getTuNgay())) {
            throw new BadRequestException("Ngày kết thúc (denNgay) không được nhỏ hơn ngày bắt đầu (tuNgay)");
        }
    }

    private Page<OrdersResponseDTO> findByStatus(OrdersSearchRequestDTO searchRequestDTO, ActiveInactiveStatus status, Pageable pageable) {
        validateSearchRequest(searchRequestDTO);
        searchRequestDTO.setStatus(status);
        Page<OrdersEntity> page = ordersRepository.findOrdersDynamic(searchRequestDTO, pageable);
        return page.map(this::fromOrdersEntityToResponseDTO);
    }

    @Override
    public Page<OrdersResponseDTO> findActiveOrdersDynamic(OrdersSearchRequestDTO searchRequestDTO, Pageable pageable) {
        return findByStatus(searchRequestDTO, ActiveInactiveStatus.ACTIVE, pageable);
    }

    @Override
    public Page<OrdersResponseDTO> findInactiveOrdersDynamic(OrdersSearchRequestDTO searchRequestDTO, Pageable pageable) {
        return findByStatus(searchRequestDTO, ActiveInactiveStatus.INACTIVE, pageable);
    }
}
