package com.example.namhoalu.api.users;

import com.example.namhoalu.service.RoutesService;
import com.example.namhoalu.service.model.routes.RoutesCreateRequestDTO;
import com.example.namhoalu.service.model.routes.RoutesResponseDTO;
import com.example.namhoalu.service.model.routes.RoutesSearchRequestDTO;
import com.example.namhoalu.service.model.routes.RoutesUpdateRequestDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class RoutesApi {
    @Autowired
    private RoutesService routesService;

    @GetMapping("/api/users/routes")
    public ResponseEntity<List<RoutesResponseDTO>> findActiveRoutesDynamic(RoutesSearchRequestDTO routesSearchRequestDTO) {
        List<RoutesResponseDTO> routesResponseDTOS = routesService.findActiveRoutesDynamic(routesSearchRequestDTO);
        return ResponseEntity.ok(routesResponseDTOS);
    }

    @GetMapping("/api/users/routes/inactive")
    public ResponseEntity<List<RoutesResponseDTO>> findInactiveRoutesDynamic(RoutesSearchRequestDTO routesSearchRequestDTO) {
        List<RoutesResponseDTO> routesResponseDTOS = routesService.findInactiveRoutesDynamic(routesSearchRequestDTO);
        return ResponseEntity.ok(routesResponseDTOS);
    }

    @PostMapping("/api/users/routes")
    public ResponseEntity<RoutesResponseDTO> createARoute(@Valid @RequestBody RoutesCreateRequestDTO routesCreateRequestDTO) {
        RoutesResponseDTO routesResponseDTO = routesService.createARoute(routesCreateRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(routesResponseDTO);
    }

    @PatchMapping("/api/users/routes/{id}/restore")
    public ResponseEntity<RoutesResponseDTO> recoverAnInactiveRoute(@PathVariable(value = "id") Integer id) {
        RoutesResponseDTO routesResponseDTO = routesService.recoverAnInactiveRoute(id);
        return ResponseEntity.ok(routesResponseDTO);
    }

    @GetMapping("/api/users/routes/{id}")
    public ResponseEntity<RoutesResponseDTO> findAnActiveRoute(@PathVariable(value = "id") Integer id) {
        RoutesResponseDTO routesResponseDTO = routesService.findAnActiveRoute(id);
        return ResponseEntity.ok(routesResponseDTO);
    }

    @PutMapping("/api/users/routes/{id}")
    public ResponseEntity<RoutesResponseDTO> updateAnActiveRoute(@PathVariable(value = "id") Integer id, @Valid @RequestBody RoutesUpdateRequestDTO routesUpdateRequestDTO) {
        RoutesResponseDTO routesResponseDTO = routesService.updateAnActiveRoute(id, routesUpdateRequestDTO);
        return ResponseEntity.ok(routesResponseDTO);
    }

    @DeleteMapping("/api/users/routes/{id}")
    public ResponseEntity<Void> deleteARoute(@PathVariable(value = "id") Integer id) {
        routesService.deleteARoute(id);
        return ResponseEntity.noContent().build();
    }

}
