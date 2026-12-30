package com.example.namhoalu.security;

import com.example.namhoalu.repositories.UsersRepository;
import com.example.namhoalu.repositories.entity.UsersEntity;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UsersRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody AuthRequest request) {
        String email = request.email().trim().toLowerCase();
        if (userRepository.existsByEmail(email)) {
            return ResponseEntity.badRequest().body(
                    Map.of("message", "Email đã tồn tại")
            );
        }

        UsersEntity user = UsersEntity.builder()
                .username(email) // hoặc lấy từ request nếu có field riêng
                .email(email)
                .password(passwordEncoder.encode(request.password().trim()))
                .role("USER")
                .build();

        userRepository.save(user);
        return ResponseEntity.ok(Map.of("message", "Đăng ký thành công"));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody AuthRequest request) {
        String email = request.email().trim().toLowerCase();
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(email, request.password().trim())
        );

        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        String token = jwtService.generateToken(userDetails);

        return ResponseEntity.ok(Map.of(
                "accessToken", token,
                "user", Map.of(
                        "id", userDetails.getId(),
                        "email", userDetails.getUsername(),
                        "username", userDetails.user().getUsername(),
                        "role", userDetails.user().getRole()
                )
        ));
    }

    // record (chính thức từ Java 16) là một loại class đặc biệt trong Java sinh ra để chứa dữ liệu bất biến (immutable data carrier), cực kỳ lý tưởng để làm DTO (Request/Response) trong Spring Boot mà không cần dùng tới @Data hay @Getter của Lombok.
    public record AuthRequest(
            @NotBlank(message = "Email không được để trống")
            @Email(message = "Email không đúng định dạng")
            String email,
            @NotBlank(message = "Mật khẩu không được để trống")
            String password
    ) {
    }
}
