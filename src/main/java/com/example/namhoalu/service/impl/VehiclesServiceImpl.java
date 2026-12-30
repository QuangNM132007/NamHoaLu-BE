package com.example.namhoalu.service.impl;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import com.example.namhoalu.globalexception.CustomsException.DuplicateResourceException;
import com.example.namhoalu.globalexception.CustomsException.ResourceNotFoundException;
import com.example.namhoalu.repositories.VehiclesRepository;
import com.example.namhoalu.repositories.entity.VehiclesEntity;
import com.example.namhoalu.service.VehiclesService;
import com.example.namhoalu.service.model.vehicles.VehiclesCreateRequestDTO;
import com.example.namhoalu.service.model.vehicles.VehiclesResponseDTO;
import com.example.namhoalu.service.model.vehicles.VehiclesSearchRequestDTO;
import com.example.namhoalu.service.model.vehicles.VehiclesUpdateRequestDTO;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class VehiclesServiceImpl implements VehiclesService {
    @Autowired
    private VehiclesRepository vehiclesRepository;

    private VehiclesResponseDTO fromVehiclesEntityToResponseDTO(VehiclesEntity vehiclesEntity) {
        return VehiclesResponseDTO.builder().soXe(vehiclesEntity.getSoXe()).loaiXe(vehiclesEntity.getLoaiXe()).taiTrong(vehiclesEntity.getTaiTrong()).status(vehiclesEntity.getStatus()).build();
    }

    @Override
    public List<VehiclesResponseDTO> findActiveVehiclesDynamic(VehiclesSearchRequestDTO vehiclesSearchRequestDTO) {
        vehiclesSearchRequestDTO.setStatus(ActiveInactiveStatus.ACTIVE);
        List<VehiclesEntity> vehiclesEntities = vehiclesRepository.findVehiclesDynamic(vehiclesSearchRequestDTO);
        return vehiclesEntities.stream().map(this::fromVehiclesEntityToResponseDTO).toList();
    }

    @Override
    public List<VehiclesResponseDTO> findInctiveVehiclesDynamic(VehiclesSearchRequestDTO vehiclesSearchRequestDTO) {
        vehiclesSearchRequestDTO.setStatus(ActiveInactiveStatus.INACTIVE);
        List<VehiclesEntity> vehiclesEntities = vehiclesRepository.findVehiclesDynamic(vehiclesSearchRequestDTO);
        return vehiclesEntities.stream().map(this::fromVehiclesEntityToResponseDTO).toList();
    }

    @Override
    public VehiclesResponseDTO createAVehicle(VehiclesCreateRequestDTO vehiclesCreateRequestDTO) {
        if (vehiclesRepository.existsBySoXeAndStatus(vehiclesCreateRequestDTO.getSoXe(), ActiveInactiveStatus.ACTIVE)) {
            throw new DuplicateResourceException("Đã tồn tại xe với số xe là " + vehiclesCreateRequestDTO.getSoXe());
        }

        if (vehiclesRepository.existsBySoXeAndStatus(vehiclesCreateRequestDTO.getSoXe(), ActiveInactiveStatus.INACTIVE)) {
            throw new DuplicateResourceException("Xe với số xe là " + vehiclesCreateRequestDTO.getSoXe() + " đã bị xóa. Có thể khôi phục lại");
        }

        VehiclesEntity vehiclesEntity = VehiclesEntity.builder().soXe(vehiclesCreateRequestDTO.getSoXe()).loaiXe(vehiclesCreateRequestDTO.getLoaiXe()).taiTrong(vehiclesCreateRequestDTO.getTaiTrong()).build();

        VehiclesEntity saved = vehiclesRepository.save(vehiclesEntity);
        return fromVehiclesEntityToResponseDTO(saved);

    }

    @Override
    public VehiclesResponseDTO recoverAnInactiveVehicle(String soXe) {
        VehiclesEntity vehiclesEntity = vehiclesRepository.findBySoXeAndStatus(soXe, ActiveInactiveStatus.INACTIVE).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy xe với số xe là " + soXe));

        vehiclesEntity.setStatus(ActiveInactiveStatus.ACTIVE);
        VehiclesEntity saved = vehiclesRepository.save(vehiclesEntity);
        return fromVehiclesEntityToResponseDTO(saved);
    }

    @Override
    public VehiclesResponseDTO getAVehicle(String soXe) {
        VehiclesEntity vehiclesEntity = vehiclesRepository.findBySoXeAndStatus(soXe, ActiveInactiveStatus.ACTIVE).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy xe với số xe là " + soXe));


        return fromVehiclesEntityToResponseDTO(vehiclesEntity);
    }

    @Override
    public VehiclesResponseDTO updateAVehicle(String soXe, VehiclesUpdateRequestDTO vehiclesUpdateRequestDTO) {
        VehiclesEntity vehiclesEntity = vehiclesRepository.findBySoXeAndStatus(soXe, ActiveInactiveStatus.ACTIVE).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy xe với số xe là " + soXe));

        vehiclesEntity.setLoaiXe(StringUtils.hasText(vehiclesUpdateRequestDTO.getLoaiXe()) ? vehiclesUpdateRequestDTO.getLoaiXe() : "");
        vehiclesEntity.setTaiTrong(vehiclesUpdateRequestDTO.getTaiTrong() != null ? vehiclesUpdateRequestDTO.getTaiTrong() : BigDecimal.ZERO);
        VehiclesEntity saved = vehiclesRepository.save(vehiclesEntity);
        return fromVehiclesEntityToResponseDTO(saved);
    }

    @Override
    public void deleteAVehicle(String soXe) {
        VehiclesEntity vehiclesEntity = vehiclesRepository.findBySoXeAndStatus(soXe, ActiveInactiveStatus.ACTIVE).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy xe với số xe là " + soXe));
        vehiclesEntity.setStatus(ActiveInactiveStatus.INACTIVE);
    }
}
