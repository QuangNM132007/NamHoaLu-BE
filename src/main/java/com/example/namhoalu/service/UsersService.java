package com.example.namhoalu.service;

import com.example.namhoalu.security.CustomUserDetails;
import com.example.namhoalu.service.model.users.*;

import java.util.List;

public interface UsersService {
    List<UsersResponseDTO> getActiveUsersDynamic(UsersSearchRequestDTO usersSearchRequestDTO);

    List<UsersResponseDTO> getInactiveUsersDynamic(UsersSearchRequestDTO usersSearchRequestDTO);

    UsersResponseDTO getAnUser(Integer id);

    UsersResponseDTO createAnUser(UsersCreateRequestDTO usersCreateRequestDTO);

    UsersResponseDTO updateAnUser(Integer id, UsersUpdateRequestDTO usersUpdateRequestDTO);

    void deleteAnUser(Integer id);

    UsersResponseDTO updateAnUserForUser(Integer id, UsersSelfUpdateDTO usersSelfUpdateDTO);

    void changeMyPassword(CustomUserDetails currentUser, UsersRequestPasswordDTO usersRequestPasswordDTO);
}
