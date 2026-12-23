package com.example.namhoalu.service;

import com.example.namhoalu.service.model.routes.RoutesCreateRequestDTO;
import com.example.namhoalu.service.model.routes.RoutesResponseDTO;
import com.example.namhoalu.service.model.routes.RoutesSearchRequestDTO;
import com.example.namhoalu.service.model.routes.RoutesUpdateRequestDTO;

import java.util.List;

public interface RoutesService {
    List<RoutesResponseDTO> findActiveRoutesDynamic(RoutesSearchRequestDTO routesSearchRequestDTO);

    List<RoutesResponseDTO> findInactiveRoutesDynamic(RoutesSearchRequestDTO routesSearchRequestDTO);

    RoutesResponseDTO createARoute(RoutesCreateRequestDTO routesCreateRequestDTO);

    RoutesResponseDTO findAnActiveRoute(Integer id);

    RoutesResponseDTO updateAnActiveRoute(Integer id, RoutesUpdateRequestDTO routesUpdateRequestDTO);

    RoutesResponseDTO recoverAnInactiveRoute(Integer id);

    void deleteARoute(Integer id);
}
