package com.example.namhoalu.service.model.users;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class UsersUpdateRequestDTO {
    @NotBlank(message = "Username không được để trống")
    @Size(max = 255, message = "Username không được vượt quá 255 ký tự")
    private String username;

    @NotBlank(message = "Password không được để trống")
    @Size(max = 255, message = "Password không được vượt quá 255 ký tự")
    private String password;

    @NotBlank(message = "Role không được để trống")
    @Size(max = 50, message = "Role không được vượt quá 50 ký tự")
    private String role;

    @Size(max = 255, message = "Full name không được vượt quá 255 ký tự")
    private String fullName;

    @Size(max = 255, message = "Email không được vượt quá 255 ký tự")
    @NotBlank(message = "Email không được để trống")
    @Email
    private String email;

    @Size(max = 50, message = "Số điện thoại không được vượt quá 50 ký tự")
    private String phone;

    @NotNull(message = "Phải cho biết trạng thái status ACTIVE/INACTIVE của user này")
    private ActiveInactiveStatus status;

}
