package com.example.namhoalu.api.users;

import com.example.namhoalu.security.CustomUserDetails;
import com.example.namhoalu.service.UsersService;
import com.example.namhoalu.service.model.users.UsersRequestPasswordDTO;
import com.example.namhoalu.service.model.users.UsersResponseDTO;
import com.example.namhoalu.service.model.users.UsersSelfUpdateDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.Map;


@RestController
public class UsersSelfApi {
    @Autowired
    private UsersService usersService;

    // API cho Users dùng được:
    @PutMapping("/api/users/me/{id}")
    @PreAuthorize("#id == authentication.principal.id")
    public ResponseEntity<UsersResponseDTO> updateAnUserForUser(@PathVariable(value = "id") Integer id, @Valid @RequestBody UsersSelfUpdateDTO usersSelfUpdateDTO) {
        UsersResponseDTO usersResponseDTO = usersService.updateAnUserForUser(id, usersSelfUpdateDTO);
        return ResponseEntity.ok().body(usersResponseDTO);
    }

    @GetMapping("/api/users/me/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','USER') and #id == authentication.principal.id")
    public ResponseEntity<UsersResponseDTO> getAnUser(@PathVariable(value = "id") Integer id) {
        return ResponseEntity.ok().body(usersService.getAnUser(id));
    }

    @PatchMapping("/api/users/me/password")
    public ResponseEntity<?> changeMyPassword(@AuthenticationPrincipal CustomUserDetails currentUser, @RequestBody @Valid UsersRequestPasswordDTO usersRequestPasswordDTO) {
        usersService.changeMyPassword(currentUser, usersRequestPasswordDTO);
        return ResponseEntity.ok(Map.of("message", "Đổi mật khẩu thành công"));
    }

   
}
