package com.example.namhoalu.service.model.Users;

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
}
