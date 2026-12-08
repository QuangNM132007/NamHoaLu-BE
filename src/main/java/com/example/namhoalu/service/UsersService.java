package com.example.namhoalu.service;

import com.example.namhoalu.service.model.Users.UsersRequestDTO;
import com.example.namhoalu.service.model.Users.UsersResponseDTO;
import com.example.namhoalu.service.model.Users.UsersSearchRequestDTO;
import com.example.namhoalu.service.model.Users.UsersSelfUpdateDTO;

import java.util.List;

public interface UsersService {
    List<UsersResponseDTO> getUsersDynamic(UsersSearchRequestDTO usersSearchRequestDTO);

    UsersResponseDTO getAnUser(Integer id);

    UsersResponseDTO createAnUser(UsersRequestDTO usersRequestDTO);

    UsersResponseDTO updateAnUser(Integer id, UsersRequestDTO usersRequestDTO);

    void deleteAnUser(Integer id);

    UsersResponseDTO updateAnUserForUser(Integer id, UsersSelfUpdateDTO usersSelfUpdateDTO);
}
