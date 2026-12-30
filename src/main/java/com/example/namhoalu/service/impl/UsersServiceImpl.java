package com.example.namhoalu.service.impl;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import com.example.namhoalu.globalexception.CustomsException.BadRequestException;
import com.example.namhoalu.globalexception.CustomsException.DuplicateResourceException;
import com.example.namhoalu.globalexception.CustomsException.ForbiddenException;
import com.example.namhoalu.globalexception.CustomsException.ResourceNotFoundException;
import com.example.namhoalu.repositories.UsersRepository;
import com.example.namhoalu.repositories.entity.UsersEntity;
import com.example.namhoalu.security.CustomUserDetails;
import com.example.namhoalu.service.UsersService;
import com.example.namhoalu.service.model.users.*;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class UsersServiceImpl implements UsersService {
    @Autowired
    private UsersRepository usersRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    private UsersResponseDTO fromUsersEntityToUsersResponseDTO(UsersEntity usersEntity) {
        UsersResponseDTO usersResponseDTO = UsersResponseDTO.builder().id(usersEntity.getId()).username(usersEntity.getUsername()).role(usersEntity.getRole()).fullName(usersEntity.getFullName()).email(usersEntity.getEmail()).phone(usersEntity.getPhone()).createdAt(usersEntity.getCreatedAt()).updatedAt(usersEntity.getUpdatedAt()).status(usersEntity.getStatus()).build();
        return usersResponseDTO;
    }

    @Override
    public List<UsersResponseDTO> getActiveUsersDynamic(UsersSearchRequestDTO usersSearchRequestDTO) {
        usersSearchRequestDTO.setStatus(ActiveInactiveStatus.ACTIVE);
        List<UsersEntity> usersEntities = usersRepository.getUsersDynamic(usersSearchRequestDTO);
        List<UsersResponseDTO> usersResponseDTOS = new ArrayList<>();
        for (UsersEntity usersEntity : usersEntities) {
            UsersResponseDTO usersResponseDTO = fromUsersEntityToUsersResponseDTO(usersEntity);
            usersResponseDTOS.add(usersResponseDTO);
        }
        return usersResponseDTOS;
    }

    @Override
    public List<UsersResponseDTO> getInactiveUsersDynamic(UsersSearchRequestDTO usersSearchRequestDTO) {
        usersSearchRequestDTO.setStatus(ActiveInactiveStatus.INACTIVE);
        List<UsersEntity> usersEntities = usersRepository.getUsersDynamic(usersSearchRequestDTO);
        List<UsersResponseDTO> usersResponseDTOS = new ArrayList<>();
        for (UsersEntity usersEntity : usersEntities) {
            UsersResponseDTO usersResponseDTO = fromUsersEntityToUsersResponseDTO(usersEntity);
            usersResponseDTOS.add(usersResponseDTO);
        }
        return usersResponseDTOS;
    }

    @Override
    public UsersResponseDTO getAnUser(Integer id) {
        UsersEntity usersEntity = usersRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Không tồn tại user với id = " + id));
        if (usersEntity.getStatus() == ActiveInactiveStatus.INACTIVE) {
            throw new BadRequestException("Tài khoản vừa tìm đã bị xóa hoặc không còn hoạt động");
        }
        return fromUsersEntityToUsersResponseDTO(usersEntity);
    }

    @Override
    public UsersResponseDTO createAnUser(UsersCreateRequestDTO usersCreateRequestDTO) {
        String email = usersCreateRequestDTO.getEmail().trim().toLowerCase();
        if (usersRepository.existsByEmail(email)) {
            throw new DuplicateResourceException("Email vừa nhập đã được sử dụng, vui lòng chọn email khác!");
        }

        UsersEntity usersEntity = UsersEntity.builder()
                .username(usersCreateRequestDTO.getUsername().trim())
                .password(passwordEncoder.encode(usersCreateRequestDTO.getPassword().trim()))
                .role(usersCreateRequestDTO.getRole().trim().toUpperCase())
                .fullName(StringUtils.hasText(usersCreateRequestDTO.getFullName()) ? usersCreateRequestDTO.getFullName().trim() : "")
                .email(email)
                .phone(StringUtils.hasText(usersCreateRequestDTO.getPhone()) ? usersCreateRequestDTO.getPhone().trim() : "")
                .build();
        UsersEntity savedUser = usersRepository.save(usersEntity);
        UsersResponseDTO usersResponseDTO = fromUsersEntityToUsersResponseDTO(savedUser);

        return usersResponseDTO;
    }

    @Override
    public UsersResponseDTO updateAnUser(Integer id, UsersUpdateRequestDTO usersUpdateRequestDTO) {
        UsersEntity usersEntity = usersRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tồn tại user với id = " + id));

        usersEntity.setUsername(usersUpdateRequestDTO.getUsername().trim());
        usersEntity.setPassword(passwordEncoder.encode(usersUpdateRequestDTO.getPassword().trim()));

        String newRole = usersUpdateRequestDTO.getRole().trim().toUpperCase();
        if ("ADMIN".equalsIgnoreCase(usersEntity.getRole()) && !"ADMIN".equals(newRole)) {
            throw new ForbiddenException("Không thể thay đổi quyền của tài khoản Admin");
        }
        usersEntity.setRole(newRole);
        usersEntity.setFullName(StringUtils.hasText(usersUpdateRequestDTO.getFullName()) ? usersUpdateRequestDTO.getFullName().trim() : "");

        String email = usersUpdateRequestDTO.getEmail().trim().toLowerCase();
        if (!email.equalsIgnoreCase(usersEntity.getEmail()) && usersRepository.existsByEmail(email)) {
            throw new DuplicateResourceException("Email vừa nhập đã được sử dụng, vui lòng chọn email khác!");
        }
        usersEntity.setEmail(email);
        usersEntity.setPhone(StringUtils.hasText(usersUpdateRequestDTO.getPhone()) ? usersUpdateRequestDTO.getPhone().trim() : "");


        usersRepository.save(usersEntity);
        return fromUsersEntityToUsersResponseDTO(usersEntity);
    }

    @Override
    public void deleteAnUser(Integer id) {
        UsersEntity usersEntity = usersRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Không tồn tại user với id = " + id));
        if (usersEntity.getRole().equalsIgnoreCase("ADMIN")) {
            throw new ForbiddenException("Không thể xóa tài khoản Admin");
        }
        usersEntity.setStatus(ActiveInactiveStatus.INACTIVE);
        usersRepository.save(usersEntity);
    }

    @Override
    public UsersResponseDTO updateAnUserForUser(Integer id, UsersSelfUpdateDTO usersSelfUpdateDTO) {
        UsersEntity usersEntity = usersRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Không tồn tại user với id = " + id));

        usersEntity.setUsername(usersSelfUpdateDTO.getUsername().trim());
        usersEntity.setFullName(StringUtils.hasText(usersSelfUpdateDTO.getFullName()) ? usersSelfUpdateDTO.getFullName().trim() : "");

        String email = usersSelfUpdateDTO.getEmail().trim().toLowerCase();
        if (!email.equalsIgnoreCase(usersEntity.getEmail()) && usersRepository.existsByEmail(email)) {
            throw new DuplicateResourceException("Email vừa nhập đã được sử dụng, vui lòng chọn email khác!");
        }
        usersEntity.setEmail(email);
        usersEntity.setPhone(StringUtils.hasText(usersSelfUpdateDTO.getPhone()) ? usersSelfUpdateDTO.getPhone().trim() : "");

        usersRepository.save(usersEntity);
        return fromUsersEntityToUsersResponseDTO(usersEntity);
    }

    @Override
    public void changeMyPassword(CustomUserDetails currentUser, UsersRequestPasswordDTO usersRequestPasswordDTO) {
        UsersEntity usersEntity = usersRepository.findById(currentUser.getId()).orElseThrow(() -> new ResourceNotFoundException("Không tồn tại user với id = " + currentUser.getId()));

        String oldPasword = usersRequestPasswordDTO.getOldPassword().trim();
        String newPassword = usersRequestPasswordDTO.getNewPassword().trim();
        String retypedPassword = usersRequestPasswordDTO.getRetypedPassword().trim();

        if (!newPassword.equals(retypedPassword)) {
            throw new BadRequestException("Mật khẩu nhập lại không khớp với mật khẩu mới");
        }

        if (!passwordEncoder.matches(oldPasword, usersEntity.getPassword())) {
            throw new BadRequestException("Mật khẩu hiện tại không chính xác");
        }

        if (newPassword.equals(oldPasword)) {
            throw new BadRequestException("Mật khẩu mới không được trùng với mật khẩu hiện tại");
        }

        usersEntity.setPassword(passwordEncoder.encode(newPassword));
        usersRepository.save(usersEntity);
    }
}
