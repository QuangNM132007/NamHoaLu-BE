package com.example.namhoalu.repositories.customs;

import com.example.namhoalu.repositories.entity.VehiclesEntity;
import com.example.namhoalu.service.model.vehicles.VehiclesSearchRequestDTO;

import java.util.List;

public interface VehiclesRepositoryCustom {
    List<VehiclesEntity> findVehiclesDynamic(VehiclesSearchRequestDTO vehiclesSearchRequestDTO);
}
