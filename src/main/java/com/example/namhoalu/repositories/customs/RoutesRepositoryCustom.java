package com.example.namhoalu.repositories.customs;

import com.example.namhoalu.service.model.routes.RoutesResponseDTO;
import com.example.namhoalu.service.model.routes.RoutesSearchRequestDTO;

import java.util.List;

public interface RoutesRepositoryCustom {
    List<RoutesResponseDTO> findRoutesDynamic(RoutesSearchRequestDTO routesSearchRequestDTO);
}
