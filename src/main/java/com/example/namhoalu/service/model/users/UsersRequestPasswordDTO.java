package com.example.namhoalu.service.model.users;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsersRequestPasswordDTO {
    @NotBlank(message = "Không được để trống mật khẩu cũ")
    @Size(max = 255, message = "Password không được vượt quá 255 ký tự")
    String oldPassword;
    @NotBlank(message = "Không được để trống mật khẩu mới")
    @Size(max = 255, message = "Password không được vượt quá 255 ký tự")
    String newPassword;
    @NotBlank(message = "Vui lòng nhâp lại mật khẩu mới")
    @Size(max = 255, message = "Password không được vượt quá 255 ký tự")
    String retypedPassword;
}
