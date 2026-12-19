package com.example.namhoalu.service.model.users;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UsersResponseDTO {
    private Integer id;
    private String username;
    private String role;
    private String fullName;
    private String email;
    private String phone;
    private ActiveInactiveStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
