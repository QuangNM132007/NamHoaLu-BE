package com.example.namhoalu.service;

import com.example.namhoalu.service.model.routes.RoutesResponseDTO;
import com.example.namhoalu.service.model.routes.RoutesSearchRequestDTO;

import java.util.List;

public interface RoutesService {
    List<RoutesResponseDTO> findActiveRoutesDynamic(RoutesSearchRequestDTO routesSearchRequestDTO);

    List<RoutesResponseDTO> findInactiveRoutesDynamic(RoutesSearchRequestDTO routesSearchRequestDTO);
}
