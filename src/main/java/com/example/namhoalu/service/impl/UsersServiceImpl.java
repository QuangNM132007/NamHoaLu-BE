package com.example.namhoalu.service.impl;

import com.example.namhoalu.globalexception.CustomsException.DuplicateResourceException;
import com.example.namhoalu.globalexception.CustomsException.ResourceNotFoundException;
import com.example.namhoalu.repositories.UsersRepository;
import com.example.namhoalu.repositories.entity.UsersEntity;
import com.example.namhoalu.service.UsersService;
import com.example.namhoalu.service.model.Users.UsersRequestDTO;
import com.example.namhoalu.service.model.Users.UsersResponseDTO;
import com.example.namhoalu.service.model.Users.UsersSearchRequestDTO;
import com.example.namhoalu.service.model.Users.UsersSelfUpdateDTO;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

// Import thêm ở đầu file UsersServiceImpl.java:

@Service
@Transactional
public class UsersServiceImpl implements UsersService {
    @Autowired
    private UsersRepository usersRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    private UsersResponseDTO fromUsersEntityToUsersResponseDTO(UsersEntity usersEntity) {
        UsersResponseDTO usersResponseDTO = UsersResponseDTO.builder().id(usersEntity.getId()).username(usersEntity.getUsername()).role(usersEntity.getRole()).fullName(usersEntity.getFullName()).email(usersEntity.getEmail()).phone(usersEntity.getPhone()).createdAt(usersEntity.getCreatedAt()).updatedAt(usersEntity.getUpdatedAt()).build();
        return usersResponseDTO;
    }

    public List<UsersResponseDTO> getUsersDynamic(UsersSearchRequestDTO usersSearchRequestDTO) {
        List<UsersEntity> usersEntities = usersRepository.getUsersDynamic(usersSearchRequestDTO);
        List<UsersResponseDTO> usersResponseDTOS = new ArrayList<>();
        for (UsersEntity usersEntity : usersEntities) {
            UsersResponseDTO usersResponseDTO = fromUsersEntityToUsersResponseDTO(usersEntity);
            usersResponseDTOS.add(usersResponseDTO);
        }
        return usersResponseDTOS;
    }

    public UsersResponseDTO getAnUser(Integer id) {
        UsersEntity usersEntity = usersRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Không tồn tại user với id = " + id));
        return fromUsersEntityToUsersResponseDTO(usersEntity);
    }

    public UsersResponseDTO createAnUser(UsersRequestDTO usersRequestDTO) {
        String email = usersRequestDTO.getEmail().trim().toLowerCase();
        if (usersRepository.existsByEmail(email)) {
            throw new DuplicateResourceException("Email vừa nhập đã được sử dụng, vui lòng chọn email khác!");
        }

        UsersEntity usersEntity = UsersEntity.builder().username(usersRequestDTO.getUsername().trim()).password(passwordEncoder.encode(usersRequestDTO.getPassword().trim())).role(usersRequestDTO.getRole().trim().toUpperCase()).fullName(StringUtils.hasText(usersRequestDTO.getFullName()) ? usersRequestDTO.getFullName().trim() : "")
                .email(email)
                .phone(StringUtils.hasText(usersRequestDTO.getPhone()) ? usersRequestDTO.getPhone().trim() : "").build();
        UsersEntity savedUser = usersRepository.save(usersEntity);
        UsersResponseDTO usersResponseDTO = fromUsersEntityToUsersResponseDTO(savedUser);

        return usersResponseDTO;
    }

    public UsersResponseDTO updateAnUser(Integer id, UsersRequestDTO usersRequestDTO) {
        UsersEntity usersEntity = usersRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tồn tại user với id = " + id));


        usersEntity.setUsername(usersRequestDTO.getUsername().trim());
        usersEntity.setPassword(passwordEncoder.encode(usersRequestDTO.getPassword().trim()));

        usersEntity.setRole(usersRequestDTO.getRole().trim().toUpperCase());

        usersEntity.setFullName(StringUtils.hasText(usersRequestDTO.getFullName()) ? usersRequestDTO.getFullName().trim() : "");

        String email = usersRequestDTO.getEmail().trim().toLowerCase();
        if (!email.equalsIgnoreCase(usersEntity.getEmail()) && usersRepository.existsByEmail(email)) {
            throw new DuplicateResourceException("Email vừa nhập đã được sử dụng, vui lòng chọn email khác!");
        }
        usersEntity.setEmail(email);
        usersEntity.setPhone(StringUtils.hasText(usersRequestDTO.getPhone()) ? usersRequestDTO.getPhone().trim() : "");

        usersRepository.save(usersEntity);
        return fromUsersEntityToUsersResponseDTO(usersEntity);
    }

    public void deleteAnUser(Integer id) {
        UsersEntity usersEntity = usersRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Không tồn tại user với id = " + id));
        usersRepository.deleteById(id);
    }

    public UsersResponseDTO updateAnUserForUser(Integer id, UsersSelfUpdateDTO usersSelfUpdateDTO) {
        UsersEntity usersEntity = usersRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Không tồn tại user với id = " + id));

        usersEntity.setUsername(usersSelfUpdateDTO.getUsername().trim());
        usersEntity.setPassword(passwordEncoder.encode(usersSelfUpdateDTO.getPassword().trim()));
        usersEntity.setFullName(StringUtils.hasText(usersSelfUpdateDTO.getFullName()) ? usersSelfUpdateDTO.getFullName() : "");
        String email = usersSelfUpdateDTO.getEmail().trim();
        if (!email.equalsIgnoreCase(usersEntity.getEmail()) && usersRepository.existsByEmail(email)) {
            throw new DuplicateResourceException("Email vừa nhập đã được sử dụng, vui lòng chọn email khác!");
        }
        usersEntity.setEmail(email);
        usersEntity.setPhone(StringUtils.hasText(usersSelfUpdateDTO.getPhone()) ? usersSelfUpdateDTO.getPhone().trim() : "");

        usersRepository.save(usersEntity);
        return fromUsersEntityToUsersResponseDTO(usersEntity);

    }
}
