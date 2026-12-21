package com.example.namhoalu.api.admin;

import com.example.namhoalu.service.UsersService;
import com.example.namhoalu.service.model.users.UsersCreateRequestDTO;
import com.example.namhoalu.service.model.users.UsersResponseDTO;
import com.example.namhoalu.service.model.users.UsersSearchRequestDTO;
import com.example.namhoalu.service.model.users.UsersUpdateRequestDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class AdminsUserApi {
    @Autowired
    private UsersService usersService;

    @GetMapping("/api/admin/users")
    public ResponseEntity<List<UsersResponseDTO>> getUsersDynamic(UsersSearchRequestDTO usersSearchRequestDTO) {
        List<UsersResponseDTO> usersResponseDTOS = usersService.getActiveUsersDynamic(usersSearchRequestDTO);
        return ResponseEntity.ok().body(usersResponseDTOS);
    }

    @GetMapping("/api/admin/users/inactive")
    public ResponseEntity<List<UsersResponseDTO>> getInactiveUsersDynamic(UsersSearchRequestDTO usersSearchRequestDTO) {
        List<UsersResponseDTO> usersResponseDTOS = usersService.getInactiveUsersDynamic(usersSearchRequestDTO);
        return ResponseEntity.ok().body(usersResponseDTOS);
    }

    @GetMapping("/api/admin/users/{id}")
    public ResponseEntity<UsersResponseDTO> getAnUser(@PathVariable(value = "id") Integer id) {
        return ResponseEntity.ok().body(usersService.getAnUser(id));
    }

    @PostMapping("/api/admin/users")
    public ResponseEntity<UsersResponseDTO> createAnUser(@Valid @RequestBody UsersCreateRequestDTO usersCreateRequestDTO) {
        UsersResponseDTO usersResponseDTO = usersService.createAnUser(usersCreateRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(usersResponseDTO);
    }


    @PutMapping("/api/admin/users/{id}")
    public ResponseEntity<UsersResponseDTO> updateAnUser(@Valid @RequestBody UsersUpdateRequestDTO usersUpdateRequestDTO, @PathVariable(value = "id") Integer id) {
        UsersResponseDTO usersResponseDTO = usersService.updateAnUser(id, usersUpdateRequestDTO);
        return ResponseEntity.ok().body(usersResponseDTO);
    }

    @DeleteMapping("/api/admin/users/{id}")
    public ResponseEntity<UsersResponseDTO> deleteAnUser(@PathVariable(value = "id") Integer id) {
        usersService.deleteAnUser(id);
        return ResponseEntity.noContent().build();
    }


}
