package com.example.namhoalu.config;

import com.example.namhoalu.enums.ActiveInactiveStatus;
import com.example.namhoalu.repositories.UsersRepository;
import com.example.namhoalu.repositories.entity.UsersEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UsersRepository usersRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.admin.username:admin}")
    private String adminUsername;

    @Value("${app.admin.email:admin@example.com}")
    private String adminEmail;

    // Đọc từ biến môi trường / file .env — KHÔNG hardcode mật khẩu thật ở đây
    @Value("${app.admin.password:}")
    private String adminPassword;

    @Override
    public void run(String... args) {
        if (usersRepository.existsByEmail(adminEmail)) {
            return;
        }

        if (adminPassword == null || adminPassword.isBlank()) {
            log.warn("Chưa cấu hình ADMIN_PASSWORD -> bỏ qua khởi tạo tài khoản ADMIN mặc định.");
            return;
        }

        UsersEntity admin = UsersEntity.builder()
                .username(adminUsername)
                .password(passwordEncoder.encode(adminPassword)) // Tự hash bằng BCryptPasswordEncoder
                .role("ADMIN") // Đổi thành "ROLE_ADMIN" hoặc Enum nếu Entity của bạn dùng kiểu đó
                .fullName("Quản trị viên")
                .email(adminEmail.trim().toLowerCase())
                .phone("0354477874")
                .status(ActiveInactiveStatus.ACTIVE)
                .build();

        usersRepository.save(admin);
        log.info(">>> Đã khởi tạo tài khoản ADMIN mặc định: {}", adminEmail);
    }
}
