package com.example.namhoalu.service.model.users;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsersSearchRequestDTO {
    private String username;
    private String role;
    private String fullName;
    private String email;
    private String phone;
    private ActiveInactiveStatus status;
}
