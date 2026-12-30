package com.example.namhoalu.service;

import com.example.namhoalu.service.model.vehicles.VehiclesCreateRequestDTO;
import com.example.namhoalu.service.model.vehicles.VehiclesResponseDTO;
import com.example.namhoalu.service.model.vehicles.VehiclesSearchRequestDTO;
import com.example.namhoalu.service.model.vehicles.VehiclesUpdateRequestDTO;

import java.util.List;

public interface VehiclesService {
    List<VehiclesResponseDTO> findActiveVehiclesDynamic(VehiclesSearchRequestDTO vehiclesSearchRequestDTO);

    List<VehiclesResponseDTO> findInctiveVehiclesDynamic(VehiclesSearchRequestDTO vehiclesSearchRequestDTO);

    VehiclesResponseDTO createAVehicle(VehiclesCreateRequestDTO vehiclesCreateRequestDTO);

    VehiclesResponseDTO recoverAnInactiveVehicle(String soXe);

    VehiclesResponseDTO getAVehicle(String soXe);

    VehiclesResponseDTO updateAVehicle(String soXe, VehiclesUpdateRequestDTO vehiclesUpdateRequestDTO);

    void deleteAVehicle(String soXe);
}
