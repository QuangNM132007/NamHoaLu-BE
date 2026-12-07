package com.example.namhoalu.repositories.customs;

import com.example.namhoalu.repositories.entity.UsersEntity;
import com.example.namhoalu.service.model.Users.UsersSearchRequestDTO;

import java.util.List;

public interface UsersRepositoryCustom {
    List<UsersEntity> getUsersDynamic(UsersSearchRequestDTO usersSearchRequestDTO);
}
