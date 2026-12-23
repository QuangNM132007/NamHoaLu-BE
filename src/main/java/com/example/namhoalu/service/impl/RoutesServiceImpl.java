package com.example.namhoalu.service.impl;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import com.example.namhoalu.globalexception.CustomsException.ResourceNotFoundException;
import com.example.namhoalu.repositories.RoutesRepository;
import com.example.namhoalu.repositories.entity.RoutesEntity;
import com.example.namhoalu.service.RoutesService;
import com.example.namhoalu.service.model.routes.RoutesCreateRequestDTO;
import com.example.namhoalu.service.model.routes.RoutesResponseDTO;
import com.example.namhoalu.service.model.routes.RoutesSearchRequestDTO;
import com.example.namhoalu.service.model.routes.RoutesUpdateRequestDTO;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class RoutesServiceImpl implements RoutesService {
    @Autowired
    private RoutesRepository routesRepository;

    private RoutesResponseDTO fromRoutesEntityToResponseDTO(RoutesEntity routesEntity) {
        return RoutesResponseDTO.builder().id(routesEntity.getId()).tenCungDuong(routesEntity.getTenCungDuong()).cuocPhi(routesEntity.getCuocPhi()).khoangCach(routesEntity.getKhoangCach()).taiTrongXe(routesEntity.getTaiTrongXe()).status(routesEntity.getStatus()).build();
    }

    @Override
    public List<RoutesResponseDTO> findActiveRoutesDynamic(RoutesSearchRequestDTO routesSearchRequestDTO) {
        routesSearchRequestDTO.setStatus(ActiveInactiveStatus.ACTIVE);
        List<RoutesEntity> routesEntities = routesRepository.findRoutesDynamic(routesSearchRequestDTO);
        return routesEntities.stream().map(this::fromRoutesEntityToResponseDTO).toList();
    }

    @Override
    public List<RoutesResponseDTO> findInactiveRoutesDynamic(RoutesSearchRequestDTO routesSearchRequestDTO) {
        routesSearchRequestDTO.setStatus(ActiveInactiveStatus.INACTIVE);
        List<RoutesEntity> routesEntities = routesRepository.findRoutesDynamic(routesSearchRequestDTO);
        return routesEntities.stream().map(this::fromRoutesEntityToResponseDTO).toList();
    }

    @Override
    public RoutesResponseDTO createARoute(RoutesCreateRequestDTO routesCreateRequestDTO) {
        RoutesEntity routesEntity = RoutesEntity.builder().tenCungDuong(routesCreateRequestDTO.getTenCungDuong()).cuocPhi(routesCreateRequestDTO.getCuocPhi()).khoangCach(routesCreateRequestDTO.getKhoangCach()).taiTrongXe(routesCreateRequestDTO.getTaiTrongXe()).build();
        RoutesEntity saved = routesRepository.save(routesEntity);
        return fromRoutesEntityToResponseDTO(saved);
    }

    @Override
    public RoutesResponseDTO findAnActiveRoute(Integer id) {
        RoutesEntity routesEntity = routesRepository.findByIdAndStatus(id, ActiveInactiveStatus.ACTIVE).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy cung đường với id là " + id));

        return fromRoutesEntityToResponseDTO(routesEntity);

    }

    @Override
    public RoutesResponseDTO updateAnActiveRoute(Integer id, RoutesUpdateRequestDTO routesUpdateRequestDTO) {
        RoutesEntity routesEntity = routesRepository.findByIdAndStatus(id, ActiveInactiveStatus.ACTIVE).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy cung đường với id là " + id));

        routesEntity.setTenCungDuong(routesUpdateRequestDTO.getTenCungDuong());
        routesEntity.setCuocPhi(routesUpdateRequestDTO.getCuocPhi());
        routesEntity.setKhoangCach(routesUpdateRequestDTO.getKhoangCach() != null ? routesUpdateRequestDTO.getKhoangCach() : BigDecimal.ZERO);
        routesEntity.setTaiTrongXe(routesUpdateRequestDTO.getTaiTrongXe() != null ? routesUpdateRequestDTO.getTaiTrongXe() : BigDecimal.ZERO);
        RoutesEntity saved = routesRepository.save(routesEntity);
        return fromRoutesEntityToResponseDTO(saved);
    }

    @Override
    public void deleteARoute(Integer id) {
        RoutesEntity routesEntity = routesRepository.findByIdAndStatus(id, ActiveInactiveStatus.ACTIVE).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy cung đường với id là " + id));

        routesEntity.setStatus(ActiveInactiveStatus.INACTIVE);
    }

    @Override
    public RoutesResponseDTO recoverAnInactiveRoute(Integer id) {
        RoutesEntity routesEntity = routesRepository.findByIdAndStatus(id, ActiveInactiveStatus.INACTIVE).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy cung đường với id là " + id));

        routesEntity.setStatus(ActiveInactiveStatus.ACTIVE);
        RoutesEntity saved = routesRepository.save(routesEntity);
        return fromRoutesEntityToResponseDTO(saved);
    }
}
