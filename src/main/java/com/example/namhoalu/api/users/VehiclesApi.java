package com.example.namhoalu.api.users;

import com.example.namhoalu.service.VehiclesService;
import com.example.namhoalu.service.model.vehicles.VehiclesCreateRequestDTO;
import com.example.namhoalu.service.model.vehicles.VehiclesResponseDTO;
import com.example.namhoalu.service.model.vehicles.VehiclesSearchRequestDTO;
import com.example.namhoalu.service.model.vehicles.VehiclesUpdateRequestDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class VehiclesApi {
    @Autowired
    private VehiclesService vehiclesService;

    @GetMapping("/api/users/vehicles")
    public ResponseEntity<List<VehiclesResponseDTO>> findActiveVehiclesDynamic(VehiclesSearchRequestDTO vehiclesSearchRequestDTO) {
        List<VehiclesResponseDTO> vehiclesResponseDTOS = vehiclesService.findActiveVehiclesDynamic(vehiclesSearchRequestDTO);
        return ResponseEntity.ok(vehiclesResponseDTOS);
    }

    @GetMapping("/api/users/vehicles/inactive")
    public ResponseEntity<List<VehiclesResponseDTO>> findInactiveVehiclesDynamic(VehiclesSearchRequestDTO vehiclesSearchRequestDTO) {
        List<VehiclesResponseDTO> vehiclesResponseDTOS = vehiclesService.findInctiveVehiclesDynamic(vehiclesSearchRequestDTO);
        return ResponseEntity.ok(vehiclesResponseDTOS);
    }

    @PostMapping("/api/users/vehicles")
    public ResponseEntity<VehiclesResponseDTO> createAVehicle(@Valid @RequestBody VehiclesCreateRequestDTO vehiclesCreateRequestDTO) {
        VehiclesResponseDTO vehiclesResponseDTO = vehiclesService.createAVehicle(vehiclesCreateRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(vehiclesResponseDTO);
    }

    @PatchMapping("/api/users/vehicles/{soXe}/restore")
    public ResponseEntity<VehiclesResponseDTO> recoverAnInactiveVehicle(@PathVariable(value = "soXe") String soXe) {
        VehiclesResponseDTO vehiclesResponseDTO = vehiclesService.recoverAnInactiveVehicle(soXe);
        return ResponseEntity.status(HttpStatus.OK).body(vehiclesResponseDTO);

    }

    @GetMapping("/api/users/vehicles/{soXe}")
    public ResponseEntity<VehiclesResponseDTO> getAVehicle(@PathVariable(value = "soXe") String soXe) {
        VehiclesResponseDTO vehiclesResponseDTO = vehiclesService.getAVehicle(soXe);
        return ResponseEntity.status(HttpStatus.OK).body(vehiclesResponseDTO);

    }

    @PutMapping("/api/users/vehicles/{soXe}")
    public ResponseEntity<VehiclesResponseDTO> updateAVehicle(@PathVariable(value = "soXe") String soXe, @Valid @RequestBody VehiclesUpdateRequestDTO vehiclesUpdateRequestDTO) {
        VehiclesResponseDTO vehiclesResponseDTO = vehiclesService.updateAVehicle(soXe, vehiclesUpdateRequestDTO);
        return ResponseEntity.status(HttpStatus.OK).body(vehiclesResponseDTO);

    }

    @DeleteMapping("/api/users/vehicles/{soXe}")
    public ResponseEntity<Void> deleteAVehicle(@PathVariable(value = "soXe") String soXe) {
        vehiclesService.deleteAVehicle(soXe);
        return ResponseEntity.noContent().build();

    }


}
