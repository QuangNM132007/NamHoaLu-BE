package com.example.namhoalu.api;

import com.example.namhoalu.service.UsersService;
import com.example.namhoalu.service.model.Users.UsersRequestDTO;
import com.example.namhoalu.service.model.Users.UsersResponseDTO;
import com.example.namhoalu.service.model.Users.UsersSearchRequestDTO;
import com.example.namhoalu.service.model.Users.UsersSelfUpdateDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UsersApi {
    @Autowired
    private UsersService usersService;

    @GetMapping("/api/users")
    public ResponseEntity<List<UsersResponseDTO>> getUsersDynamic(UsersSearchRequestDTO usersSearchRequestDTO) {
        List<UsersResponseDTO> usersResponseDTOS = usersService.getUsersDynamic(usersSearchRequestDTO);
        return ResponseEntity.ok().body(usersResponseDTOS);
    }

    @GetMapping("/api/users/{id}")
    public ResponseEntity<UsersResponseDTO> getAnUser(@PathVariable(value = "id") Integer id) {
        return ResponseEntity.ok().body(usersService.getAnUser(id));
    }

    @PostMapping("/api/users")
    public ResponseEntity<UsersResponseDTO> createAnUser(@Valid @RequestBody UsersRequestDTO usersRequestDTO) {
        UsersResponseDTO usersResponseDTO = usersService.createAnUser(usersRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(usersResponseDTO);
    }


    @PutMapping("/api/users/{id}")
    public ResponseEntity<UsersResponseDTO> updateAnUser(@Valid @RequestBody UsersRequestDTO usersRequestDTO, @PathVariable(value = "id") Integer id) {
        UsersResponseDTO usersResponseDTO = usersService.updateAnUser(id, usersRequestDTO);
        return ResponseEntity.ok().body(usersResponseDTO);
    }

    @DeleteMapping("/api/users/{id}")
    public ResponseEntity<UsersResponseDTO> deleteAnUser(@PathVariable(value = "id") Integer id) {
        usersService.deleteAnUser(id);
        return ResponseEntity.noContent().build();
    }

    // API cho Users dùng được:
    @PutMapping("/api/users/me/{id}")
    @PreAuthorize("#id = authentication.principal.id")
    public ResponseEntity<UsersResponseDTO> updateAnUserForUser(@PathVariable(value = "id") Integer id, @Valid @RequestBody UsersSelfUpdateDTO usersSelfUpdateDTO) {
        UsersResponseDTO usersResponseDTO = usersService.updateAnUserForUser(id, usersSelfUpdateDTO);
        return ResponseEntity.ok().body(usersResponseDTO);
    }


}
