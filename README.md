# NamHoaLu - Backend REST API

Hệ thống Backend quản lý B2B (khách hàng, nhóm hàng hóa, hàng hóa, người dùng) cho **NamHoaLu**, xây dựng bằng Spring
Boot & SQL Server.

---

## 1. Công nghệ sử dụng

- **Java:** 25
- **Framework:** Spring Boot `4.2.0`
- **Database:** Microsoft SQL Server (`NamHoaLu`, cổng `1433`)
- **ORM:** Spring Data JPA / Hibernate (`ddl-auto=validate`, bật `use_nationalized_character_data=true` cho Unicode SQL Server)
- **Database Migration:** Flyway (`spring-boot-starter-flyway` + `flyway-sqlserver`, script tại `src/main/resources/db/migration/`)
- **Bảo mật:** Spring Security (Stateless) + JWT (`jjwt 0.13.0`) + BCrypt
- **Validation:** Jakarta Bean Validation (`@Valid`)
- **API Docs:** SpringDoc OpenAPI / Swagger UI (`3.2.1`)
- **Tiện ích:** Lombok, Spring Boot DevTools, Spring Mail

---

## 2. Chạy dự án & Swagger UI

1. Đảm bảo SQL Server đang chạy ở `localhost:1433` và đã tạo sẵn database `NamHoaLu`.
2. Copy file `.env.example` thành `.env` ở thư mục gốc và điền các biến môi trường (`DB_USERNAME`, `DB_PASSWORD`, `JWT_SECRET`, `ADMIN_USERNAME`, `ADMIN_EMAIL`, `ADMIN_PASSWORD`). File `.env` đã nằm trong `.gitignore`.
3. Chạy ứng dụng (Flyway sẽ tự động chạy migration từ `src/main/resources/db/migration/`, và `DataInitializer` tự khởi tạo tài khoản `ADMIN` mặc định nếu chưa tồn tại):
   ```bash
   ./mvnw spring-boot:run
   ```
4. Mở Swagger UI để test API (hỗ trợ nút **Authorize** dán JWT Bearer Token):
   - `http://localhost:8080/swagger-ui/index.html`

---

## 3. Cấu trúc thư mục chính (`src/main/java/com/example/namhoalu`)

```text
├── api/
│   ├── admin/                 # Controller cho quản trị (Users)
│   └── users/                 # Controller cho user (tài khoản cá nhân, Customers, ProductGroups, Products)
├── config/
│   ├── OpenApiConfig.java     # Cấu hình Swagger UI + Bearer JWT
│   └── DataInitializer.java   # Tự động khởi tạo tài khoản ADMIN mặc định từ .env
├── enums/
│   └── ActiveInactiveStatus.java  # Trạng thái ACTIVE / INACTIVE (Soft Delete)
├── globalexception/
│   ├── GlobalExceptionHandler.java  # Bắt lỗi tập trung (@RestControllerAdvice)
│   ├── CustomsException/      # BadRequest, DuplicateResource, Forbidden, ResourceNotFound
│   └── ErrorDTO/              # ErrorResponseDTO chuẩn hóa JSON lỗi
├── repositories/
│   ├── entity/                # JPA Entities (UsersEntity, CustomersEntity, ProductGroupsEntity, ProductsEntity)
│   ├── customs/               # Custom Repository (tìm kiếm động cho Users, Customers, Products)
│   └── *Repository.java       # Spring Data JPA Repositories
├── security/
│   ├── AuthController.java    # Đăng ký & Đăng nhập trả JWT
│   ├── SecurityConfig.java    # Phân quyền, CORS, Stateless session, BCrypt
│   ├── JwtService.java        # Tạo & xác thực JWT
│   ├── JwtAuthenticationFilter.java
│   ├── CustomUserDetails*.java
│   └── handler/               # Custom 401 Unauthorized & 403 Forbidden JSON
└── service/
    ├── *Service.java          # Service interfaces
    ├── impl/                  # Service implementations
    └── model/                 # Request / Response / Search DTOs theo từng module
```

---

## 4. Tiến độ các bảng Database & Module

| Bảng DB       | Entity |        Repository        |                   Service                    |      API Controller      | Trạng thái                                  |
|:--------------|:------:|:------------------------:|:--------------------------------------------:|:------------------------:|:--------------------------------------------|
| `USERS`       |   ✅   |      ✅ (+ Custom)       |                      ✅                      | ✅ (Auth + Admin + Self) | Đã hoàn thành                               |
| `KHACHHANG`   |   ✅   | ✅ (+ Custom + Pageable) |                      ✅                      |     ✅ (Users CRUD)      | Đã hoàn thành                               |
| `NHOMHANGHOA` |   ✅   |            ✅            |                      ✅                      |     ✅ (Users CRUD)      | Đã hoàn thành                               |
| `HANGHOA`     |   ✅   | ✅ (+ Custom + Pageable) |                      ✅                      |     ✅ (Users CRUD)      | Đã hoàn thành                               |
| `HANGHOAKHAC` |   ⬜   |            ⬜            |                      ⬜                      |            ⬜            | Chưa làm                                    |

---

## 5. Danh sách các API đã làm

### 5.1. Xác thực (`AuthController` — Public)

| Method | Endpoint             | Mô tả                                                                                      |
|:-------|:---------------------|:-------------------------------------------------------------------------------------------|
| `POST` | `/api/auth/register` | Đăng ký tài khoản mới (role mặc định `USER`, kiểm tra trùng email, mã hóa mật khẩu BCrypt) |
| `POST` | `/api/auth/login`    | Đăng nhập bằng `email` + `password`, trả về `accessToken` (JWT) và thông tin user          |

### 5.2. Người dùng tự quản lý (`UsersSelfApi` — Yêu cầu đăng nhập)

| Method  | Endpoint                 | Mô tả                                                                                |
|:--------|:-------------------------|:-------------------------------------------------------------------------------------|
| `GET`   | `/api/users/me/{id}`     | Xem thông tin cá nhân (`@PreAuthorize` chỉ cho xem đúng `id` của chính mình)         |
| `PUT`   | `/api/users/me/{id}`     | Tự cập nhật thông tin cá nhân (`@PreAuthorize` chỉ cho sửa đúng `id` của chính mình) |
| `PATCH` | `/api/users/me/password` | Đổi mật khẩu của tài khoản đang đăng nhập (lấy user từ `@AuthenticationPrincipal`)   |

### 5.3. Quản lý Users (`AdminsUserApi`)

| Method   | Endpoint                | Mô tả                                                                                    |
|:---------|:------------------------|:-----------------------------------------------------------------------------------------|
| `GET`    | `/api/admin/users`      | Tìm kiếm động danh sách user (lọc theo `username`, `role`, `fullName`, `email`, `phone`) |
| `GET`    | `/api/admin/users/{id}` | Lấy chi tiết 1 user theo `id`                                                            |
| `POST`   | `/api/admin/users`      | Tạo user mới (`201 Created`)                                                             |
| `PUT`    | `/api/admin/users/{id}` | Cập nhật thông tin user theo `id`                                                        |
| `DELETE` | `/api/admin/users/{id}` | Xóa user theo `id` (`204 No Content`)                                                    |

### 5.4. Quản lý Khách hàng (`CustomersApi`)

| Method   | Endpoint                      | Mô tả                                                                                                                                                       |
|:---------|:------------------------------|:------------------------------------------------------------------------------------------------------------------------------------------------------------|
| `GET`    | `/api/users/customers`        | Tìm kiếm động + phân trang (`page=0`, `size=10`, sort theo `maKh ASC`). Lọc theo `maKh`, `tenKh`, `diaChi`, `mst`, `dienThoai`, `daiDien`, `cccd`, `status` |
| `GET`    | `/api/users/customers/{maKh}` | Lấy chi tiết 1 khách hàng theo `maKh`                                                                                                                       |
| `POST`   | `/api/users/customers`        | Tạo mới khách hàng (`201 Created`)                                                                                                                          |
| `PUT`    | `/api/users/customers/{maKh}` | Cập nhật thông tin khách hàng theo `maKh`                                                                                                                   |
| `DELETE` | `/api/users/customers/{maKh}` | Xóa mềm khách hàng (`status = INACTIVE`, `204 No Content`)                                                                                                  |

### 5.5. Quản lý Nhóm hàng hóa (`ProductGroupsApi`)

| Method   | Endpoint                                  | Mô tả                                                                                                 |
|:---------|:------------------------------------------|:------------------------------------------------------------------------------------------------------|
| `GET`    | `/api/users/product-groups`               | Lấy danh sách nhóm hàng hóa (lọc theo `tenNhomHangHoa`, `status`)                                     |
| `GET`    | `/api/users/product-groups/{id}`          | Lấy chi tiết 1 nhóm hàng hóa theo `id`                                                                |
| `POST`   | `/api/users/product-groups`               | Tạo mới nhóm hàng hóa (`201 Created`)                                                                 |
| `PUT`    | `/api/users/product-groups/{id}`          | Cập nhật tên nhóm hàng hóa theo `id`                                                                  |
| `DELETE` | `/api/users/product-groups/{id}`          | Xóa mềm nhóm hàng hóa (`INACTIVE`, chặn nếu còn hàng hóa `ACTIVE`, `204 No Content`)                  |
| `DELETE` | `/api/users/product-groups/{id}/products` | Xóa mềm toàn bộ hàng hóa thuộc nhóm hàng hóa `id` (`204 No Content`)                                  |

### 5.6. Quản lý Hàng hóa (`ProductsApi`)

| Method   | Endpoint                   | Mô tả                                                                                                              |
|:---------|:---------------------------|:-------------------------------------------------------------------------------------------------------------------|
| `GET`    | `/api/users/products`      | Tìm kiếm động + phân trang (`page=0`, `size=10`, sort theo `maHangHoa ASC`). Lọc theo tên, ĐVT, kích thước, nhóm, `status` |
| `GET`    | `/api/users/products/{id}` | Lấy chi tiết 1 hàng hóa theo `id`                                                                                  |
| `POST`   | `/api/users/products`      | Tạo mới hàng hóa (`201 Created`)                                                                                   |
| `PUT`    | `/api/users/products/{id}` | Cập nhật thông tin hàng hóa theo `id` (chặn gán vào nhóm `INACTIVE`)                                               |
| `DELETE` | `/api/users/products/{id}` | Xóa mềm hàng hóa (`status = INACTIVE`, `204 No Content`)                                                           |

---

## 6. Bảo mật, CORS & Xử lý lỗi

- **JWT & Stateless Session:** Mọi request (trừ `/api/auth/**` và Swagger) cần gửi header
  `Authorization: Bearer <token>`. Token có hạn 24h (`86400000 ms`).
- **CORS:** Đang mở cho `http://localhost:3000` và `http://localhost:5173` với các method
  `GET, POST, PUT, PATCH, DELETE, OPTIONS`.
- **Xử lý lỗi tập trung (`GlobalExceptionHandler`):** Trả về JSON thống nhất
  `ErrorResponseDTO(status, message, timestamp)`:
    - `400 Bad Request`: `MethodArgumentNotValidException`, `BadRequestException`, `IllegalArgumentException`
    - `401 Unauthorized`: `BadCredentialsException`, `CustomAuthenticationEntryPoint`
    - `403 Forbidden`: `ForbiddenException`, `CustomAccessDeniedHandler`
    - `404 Not Found`: `ResourceNotFoundException`
    - `409 Conflict`: `DuplicateResourceException`

---

## 7. Ghi chú & Việc cần làm tiếp (TODO)

- [ ] **Viết Unit Test:** Bổ sung unit test cho các tầng Service / Controller / Repository (JUnit 5 + Mockito).
- [ ] **Làm API xuất Excel** (export danh sách dữ liệu ra file `.xlsx`).
- [ ] **Làm Audit Log** (ghi nhận lịch sử thao tác tạo/sửa/xóa, người thực hiện, thời gian).
- [ ] **Phát triển tiếp module `HANGHOAKHAC`** (Entity, Repository, Service, CRUD API).
