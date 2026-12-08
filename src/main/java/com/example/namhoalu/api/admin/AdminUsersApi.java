package com.example.namhoalu.api.admin;

import com.example.namhoalu.service.UsersService;
import com.example.namhoalu.service.model.Users.UsersRequestDTO;
import com.example.namhoalu.service.model.Users.UsersResponseDTO;
import com.example.namhoalu.service.model.Users.UsersSearchRequestDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class AdminUsersApi {
    @Autowired
    private UsersService usersService;

    @GetMapping("/api/admin/users")
    public ResponseEntity<List<UsersResponseDTO>> getUsersDynamic(UsersSearchRequestDTO usersSearchRequestDTO) {
        List<UsersResponseDTO> usersResponseDTOS = usersService.getUsersDynamic(usersSearchRequestDTO);
        return ResponseEntity.ok().body(usersResponseDTOS);
    }

    @GetMapping("/api/admin/users/{id}")
    public ResponseEntity<UsersResponseDTO> getAnUser(@PathVariable(value = "id") Integer id) {
        return ResponseEntity.ok().body(usersService.getAnUser(id));
    }

    @PostMapping("/api/admin/users")
    public ResponseEntity<UsersResponseDTO> createAnUser(@Valid @RequestBody UsersRequestDTO usersRequestDTO) {
        UsersResponseDTO usersResponseDTO = usersService.createAnUser(usersRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(usersResponseDTO);
    }


    @PutMapping("/api/admin/users/{id}")
    public ResponseEntity<UsersResponseDTO> updateAnUser(@Valid @RequestBody UsersRequestDTO usersRequestDTO, @PathVariable(value = "id") Integer id) {
        UsersResponseDTO usersResponseDTO = usersService.updateAnUser(id, usersRequestDTO);
        return ResponseEntity.ok().body(usersResponseDTO);
    }

    @DeleteMapping("/api/admin/users/{id}")
    public ResponseEntity<UsersResponseDTO> deleteAnUser(@PathVariable(value = "id") Integer id) {
        usersService.deleteAnUser(id);
        return ResponseEntity.noContent().build();
    }


}
