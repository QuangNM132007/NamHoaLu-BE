package com.example.namhoalu.repositories.customs;

import com.example.namhoalu.repositories.entity.RoutesEntity;
import com.example.namhoalu.service.model.routes.RoutesSearchRequestDTO;

import java.util.List;

public interface RoutesRepositoryCustom {
    List<RoutesEntity> findRoutesDynamic(RoutesSearchRequestDTO routesSearchRequestDTO);
}
