# NamHoaLu - Backend REST API

Hệ thống Backend quản lý B2B (khách hàng, nhóm hàng hóa, hàng hóa, người dùng) cho **NamHoaLu**, xây dựng bằng Spring
Boot & SQL Server.

---

## 1. Công nghệ sử dụng

- **Java:** 25
- **Framework:** Spring Boot `4.2.0`
- **Database:** Microsoft SQL Server (`NamHoaLu`, cổng `1433`)
- **ORM:** Spring Data JPA / Hibernate (`ddl-auto=update`)
- **Bảo mật:** Spring Security (Stateless) + JWT (`jjwt 0.13.0`) + BCrypt
- **Validation:** Jakarta Bean Validation (`@Valid`)
- **API Docs:** SpringDoc OpenAPI / Swagger UI (`3.2.1`)
- **Tiện ích:** Lombok, Spring Boot DevTools, Spring Mail

---

## 2. Chạy dự án & Swagger UI

1. Đảm bảo SQL Server đang chạy ở `localhost:1433` và đã có database `NamHoaLu`.
2. Kiểm tra cấu hình kết nối DB trong `src/main/resources/application.properties`.
3. Chạy ứng dụng:
   ```bash
   ./mvnw spring-boot:run
   ```
4. Mở Swagger UI để test API (hỗ trợ nút **Authorize** dán JWT Bearer Token):
    - `http://localhost:8080/swagger-ui/index.html`

---

## 3. Cấu trúc thư mục chính (`src/main/java/com/example/namhoalu`)

```text
├── api/
│   ├── admin/                 # Controller cho quản trị (Users, Customers)
│   └── users/                 # Controller cho user (tài khoản cá nhân, ProductGroups)
├── config/
│   └── OpenApiConfig.java     # Cấu hình Swagger UI + Bearer JWT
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
| `KHACHHANG`   |   ✅   | ✅ (+ Custom + Pageable) |                      ✅                      |     ✅ (Admin CRUD)      | Đã hoàn thành                               |
| `NHOMHANGHOA` |   ✅   |            ✅            |                      ✅                      |     ✅ (Users CRUD)      | Đã hoàn thành                               |
| `HANGHOA`     |   ✅   |      ✅ (+ Custom)       |                      ✅                      |     ✅ (Users Demo)      | Đã xong bản Demo API                        |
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

| Method   | Endpoint                      | Mô tả                                                                                                                                             |
|:---------|:------------------------------|:--------------------------------------------------------------------------------------------------------------------------------------------------|
| `GET`    | `/api/admin/customers`        | Tìm kiếm động + phân trang (`page=0`, `size=10`, sort theo `maKh ASC`). Lọc theo `maKh`, `tenKh`, `diaChi`, `mst`, `dienThoai`, `daiDien`, `cccd` |
| `GET`    | `/api/admin/customers/{maKh}` | Lấy chi tiết 1 khách hàng theo `maKh`                                                                                                             |
| `POST`   | `/api/admin/customers`        | Tạo mới khách hàng (`201 Created`)                                                                                                                |
| `PUT`    | `/api/admin/customers/{maKh}` | Cập nhật thông tin khách hàng theo `maKh`                                                                                                         |
| `DELETE` | `/api/admin/customers/{maKh}` | Xóa khách hàng theo `maKh` (`204 No Content`)                                                                                                     |

### 5.5. Quản lý Nhóm hàng hóa (`ProductGroupsApi`)

| Method   | Endpoint                         | Mô tả                                                                   |
|:---------|:---------------------------------|:------------------------------------------------------------------------|
| `GET`    | `/api/users/product-groups`      | Lấy danh sách nhóm hàng hóa (có lọc theo `tenNhomHangHoa` chứa từ khóa) |
| `GET`    | `/api/users/product-groups/{id}` | Lấy chi tiết 1 nhóm hàng hóa theo `id`                                  |
| `POST`   | `/api/users/product-groups`      | Tạo mới nhóm hàng hóa (`201 Created`)                                   |
| `PUT`    | `/api/users/product-groups/{id}` | Cập nhật tên nhóm hàng hóa theo `id`                                    |
| `DELETE` | `/api/users/product-groups/{id}` | Xóa nhóm hàng hóa theo `id` (`204 No Content`)                          |

### 5.6. Quản lý Hàng hóa (`ProductsApi` — Tạm thời bản Demo)

| Method   | Endpoint                   | Mô tả                                          |
|:---------|:---------------------------|:-----------------------------------------------|
| `GET`    | `/api/users/products`      | Tìm kiếm động danh sách hàng hóa               |
| `GET`    | `/api/users/products/{id}` | Lấy chi tiết 1 hàng hóa theo `id`              |
| `POST`   | `/api/users/products`      | Tạo mới hàng hóa (`201 Created`)               |
| `PUT`    | `/api/users/products/{id}` | Cập nhật thông tin hàng hóa theo `id`          |
| `DELETE` | `/api/users/products/{id}` | Xóa hàng hóa theo `id` (`204 No Content`)      |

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

- [ ] **Thêm Soft Delete cho các bảng** (bổ sung cột đánh dấu xóa mềm cho `USERS`, `KHACHHANG`, `NHOMHANGHOA`, `HANGHOA`, ... và cập nhật logic lọc/xóa ở Entity, Repository, Service).
- [ ] **Fix ràng buộc khóa ngoại (Foreign Key) & luồng xóa `NHOMHANGHOA`:**
  - Khi xóa một nhóm hàng hóa (`NHOMHANGHOA`), yêu cầu migrate toàn bộ `HANGHOA` / `HANGHOAKHAC` đang thuộc nhóm đó sang một nhóm hàng hóa đích khác rồi mới xóa nhóm hiện tại.
  - Nếu chưa có / không truyền nhóm hàng hóa đích hợp lệ (hoặc không còn nhóm nào khác), BE quăng lỗi (`400 Bad Request` / `404 Not Found`) yêu cầu tạo/chọn nhóm hàng hóa đích trước.
  - Bổ sung kiểm tra tồn tại FK khi tạo/sửa và xử lý `DataIntegrityViolationException` trong `GlobalExceptionHandler` (`409 Conflict`).
- [ ] **Migrate SQL vào Flyway:** Đưa toàn bộ script tạo bảng, khóa ngoại, seed data và migration soft delete vào `src/main/resources/db/migration/` (chuyển từ `ddl-auto=update` sang quản lý schema bằng Flyway).
- [ ] **Viết Unit Test:** Bổ sung unit test cho các tầng Service / Controller / Repository (JUnit 5 + Mockito).
- [ ] **Phân trang (`Pageable`) cho API `products`** (`GET /api/users/products` tương tự `customers`).
- [ ] **Làm API xuất Excel** (export danh sách dữ liệu ra file `.xlsx`).
- [ ] **Làm Audit Log** (ghi nhận lịch sử thao tác tạo/sửa/xóa, người thực hiện, thời gian).
- [x] **Sửa rule phân quyền Admin trong `SecurityConfig.java`:** Đã sửa thành `"/api/admin/**"` để chặn role `USER` truy cập các API admin.
- [x] **Bổ sung cấu hình Hibernate Unicode cho SQL Server** (`spring.jpa.properties.hibernate.use_nationalized_character_data=true`) để tránh tạo cột `VARCHAR` làm lỗi dấu tiếng Việt.
- [ ] **Phát triển tiếp module `HANGHOAKHAC`** (Entity, Repository, Service, CRUD API).
