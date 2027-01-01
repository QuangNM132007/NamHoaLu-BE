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

## 2. Hướng dẫn chạy dự án & Flyway Migration

### 2.1. Yêu cầu môi trường
- **JDK 25**
- **Microsoft SQL Server** chạy ở `localhost:1433`
- Tạo sẵn database trống tên **`NamHoaLu`** (Flyway chỉ chạy migration bên trong DB đã tồn tại, không tự tạo database):
  ```sql
  CREATE DATABASE NamHoaLu;
  ```

### 2.2. Cấu hình biến môi trường (`.env`)
Copy file `.env.example` thành `.env` tại thư mục gốc (`.env` đã được khai báo trong `.gitignore` nên không bị đẩy lên Git):
```properties
DB_USERNAME=sa
DB_PASSWORD=your_sqlserver_password
JWT_SECRET=your_very_long_jwt_secret_key_at_least_32_chars
ADMIN_USERNAME=admin
ADMIN_EMAIL=admin@namhoalu.com
ADMIN_PASSWORD=your_admin_password
```

### 2.3. Khởi chạy & Cơ chế Flyway Migration
Chạy ứng dụng:
```bash
./mvnw spring-boot:run
```
Khi khởi động, Spring Boot sẽ tự động thực hiện theo thứ tự:
1. **Flyway** quét `src/main/resources/db/migration/`, tạo bảng lịch sử `dbo.flyway_schema_history` và chạy lần lượt các file migration chưa áp dụng:
   | Version | File migration | Nội dung |
   | :--- | :--- | :--- |
   | `V1` | `V1__init.sql` | Tạo `USERS`, `KHACHHANG`, `NHOMHANGHOA`, `HANGHOA` + seed data mẫu |
   | `V2` | `V2__create_hop_dong_thue_kho.sql` | Tạo `HOPDONGTHUEKHO` + FK sang `KHACHHANG` & `CHECK` constraint |
   | `V3` | `V3__create_master_categories.sql` | Tạo `NGHIEPVU`, `CUNGDUONG`, `XE` |
   | `V4` | `V4__create_nhap_xuat.sql` | Tạo `NHAPXUAT`, `NHAPXUAT_CHITIET` |
   | `V5` | `V5__create_don_hang_dieu_van.sql` | Tạo `DONHANG`, `DONHANG_CHITIET`, `DIEUVAN`, `DIEUVAN_CHITIET` + gắn FK cho `NHAPXUAT` & Indexes |
   | `V6` | `V6__add_version_to_nhapxuat.sql` | Thêm cột `Version` (`BIGINT DEFAULT 0`) vào `NHAPXUAT` phục vụ Optimistic Locking (`@Version`) |
2. **Hibernate** chạy ở chế độ `ddl-auto=validate` để đối chiếu toàn bộ JPA Entity khớp 100% với schema vừa migrate.
3. **`DataInitializer`** tự động khởi tạo tài khoản `ADMIN` mặc định từ biến `ADMIN_*` trong `.env` (nếu email chưa tồn tại).

> **Lưu ý khi làm việc với Flyway:**
> - **Không chỉnh sửa file `V*__*.sql` đã chạy thành công** trên DB (sẽ gây lỗi `Validate failed: Migrations have failed validation / checksum mismatch`). Mọi thay đổi schema mới hãy tạo file tăng version tiếp theo (`V7__...sql`).
> - Nếu gắn Flyway vào một DB đã có bảng sẵn từ trước, dự án đã bật sẵn `spring.flyway.baseline-on-migrate=true`.
> - Kiểm tra lịch sử migration trong SQL Server bằng lệnh: `SELECT * FROM dbo.flyway_schema_history;`

### 2.4. Swagger UI
Mở trình duyệt để test API (hỗ trợ nút **Authorize** dán JWT Bearer Token):
- `http://localhost:8080/swagger-ui/index.html`

---

## 3. Cấu trúc thư mục chính (`src/main/java/com/example/namhoalu`)

```text
├── api/
│   ├── admin/                 # Controller cho quản trị (Users)
│   └── users/                 # Controller cho user (Self, Customers, ProductGroups, Products, Contracts, BusinessTypes, Routes, Vehicles)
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
│   ├── entity/                # JPA Entities (10 entities hiện tại)
│   ├── customs/               # Custom Repository (tìm kiếm động + phân trang SQL Server)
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

## 4. Sơ đồ Cơ sở dữ liệu (ERD)

Sơ đồ ERD hiện tại tổng hợp toàn bộ 14 bảng đã được định nghĩa trong Flyway (`V1` → `V5`):

```mermaid
erDiagram
    USERS {
        int id PK
        nvarchar username
        nvarchar email UK
        nvarchar role
        nvarchar status
    }

    KHACHHANG {
        nvarchar MaKH PK
        nvarchar TenKH
        nvarchar MST
        nvarchar DienThoai
        nvarchar status
    }

    NHOMHANGHOA {
        int MaNhomHangHoa PK
        nvarchar TenNhomHangHoa
        nvarchar status
    }

    HANGHOA {
        int MaHangHoa PK
        nvarchar TenHH
        nvarchar dvt
        decimal KhoiLuong
        decimal Gia
        int MaNhomHangHoa FK
        nvarchar status
    }

    HOPDONGTHUEKHO {
        int id PK
        nvarchar So
        nvarchar MaKH FK
        decimal DienTich
        decimal KL1MetVuong
        decimal GiaThue
        datetime2 TuNgay
        datetime2 DenNgay
        datetime2 NgayThanhLy
        nvarchar status
    }

    NGHIEPVU {
        nvarchar MaNghiepVu PK
        nvarchar TenNghiepVu
        nvarchar Status
    }

    CUNGDUONG {
        int id PK
        nvarchar TenCungDuong
        decimal CuocPhi
        decimal KhoangCach
        decimal TaiTrongXe
        nvarchar Status
    }

    XE {
        nvarchar SoXe PK
        nvarchar LoaiXe
        decimal TaiTrong
        nvarchar Status
    }

    NHAPXUAT {
        nvarchar Id PK
        nvarchar SCT
        nvarchar Loai
        datetime2 Ngay
        nvarchar MaKHThue FK
        nvarchar MaKH FK
        int MaHDThueKho FK
        nvarchar MaNghiepVu FK
        nvarchar SoXe FK
        int CungDuongId FK
        nvarchar DonHangId FK
        nvarchar DieuVanId FK
        nvarchar Status
        bigint Version
    }

    NHAPXUAT_CHITIET {
        int Id PK
        nvarchar NhapXuatId FK
        int MaHH FK
        decimal SL
        decimal KL
        decimal DG
        int ChiTietDonHangId FK
        int DieuVanChiTietId FK
        nvarchar Status
    }

    DONHANG {
        nvarchar Id PK
        nvarchar SCT
        datetime2 Ngay
        nvarchar MaKH FK
        int UserId FK
        bit IsDaXuLy
        nvarchar Status
    }

    DONHANG_CHITIET {
        int Id PK
        nvarchar DonHangId FK
        int MaHH FK
        nvarchar MaNCC FK
        decimal SL
        decimal SLTonKho
        decimal SLCanMua
        nvarchar Status
    }

    DIEUVAN {
        nvarchar Id PK
        nvarchar SCT
        datetime2 Ngay
        nvarchar MaNVGH1 FK
        nvarchar MaNVGH2 FK
        nvarchar TaiXe FK
        nvarchar MaKHThueVC FK
        nvarchar SoXe FK
        int CungDuongId FK
        decimal CuocPhi
        nvarchar Status
    }

    DIEUVAN_CHITIET {
        int Id PK
        nvarchar DieuVanId FK
        int DonHangChiTietId FK
    }

    NHOMHANGHOA ||--o{ HANGHOA : "chua"
    KHACHHANG ||--o{ HOPDONGTHUEKHO : "thue kho"
    KHACHHANG ||--o{ NHAPXUAT : "chu hang / doi tac"
    HOPDONGTHUEKHO ||--o{ NHAPXUAT : "thuoc hop dong"
    NGHIEPVU ||--o{ NHAPXUAT : "loai nghiep vu"
    XE ||--o{ NHAPXUAT : "van chuyen"
    CUNGDUONG ||--o{ NHAPXUAT : "tuyen duong"
    NHAPXUAT ||--o{ NHAPXUAT_CHITIET : "gom chi tiet"
    HANGHOA ||--o{ NHAPXUAT_CHITIET : "hang nhap xuat"

    KHACHHANG ||--o{ DONHANG : "dat hang"
    USERS ||--o{ DONHANG : "phu trach"
    DONHANG ||--o{ DONHANG_CHITIET : "gom chi tiet"
    HANGHOA ||--o{ DONHANG_CHITIET : "san pham"
    KHACHHANG ||--o{ DONHANG_CHITIET : "nha cung cap"

    KHACHHANG ||--o{ DIEUVAN : "tai xe / NVGH / KH thue VC"
    XE ||--o{ DIEUVAN : "su dung xe"
    CUNGDUONG ||--o{ DIEUVAN : "theo cung duong"
    DIEUVAN ||--o{ DIEUVAN_CHITIET : "gom chuyen"
    DONHANG_CHITIET ||--o{ DIEUVAN_CHITIET : "giao dong hang"

    DONHANG ||--o{ NHAPXUAT : "phat sinh phieu"
    DIEUVAN ||--o{ NHAPXUAT : "sinh phieu xuat"
    DONHANG_CHITIET ||--o{ NHAPXUAT_CHITIET : "lien ket"
    DIEUVAN_CHITIET ||--o{ NHAPXUAT_CHITIET : "lien ket"
```

---

## 4.1. Tiến độ các bảng Database & Module

| Bảng DB            | Flyway | Entity |        Repository        | Service |      API Controller      | Trạng thái              |
|:-------------------|:------:|:------:|:------------------------:|:-------:|:------------------------:|:------------------------|
| `USERS`            |  `V1`  |   ✅   |      ✅ (+ Custom)       |   ✅    | ✅ (Auth + Admin + Self) | Đã hoàn thành           |
| `KHACHHANG`        |  `V1`  |   ✅   | ✅ (+ Custom + Pageable) |   ✅    |     ✅ (Users CRUD)      | Đã hoàn thành           |
| `NHOMHANGHOA`      |  `V1`  |   ✅   |            ✅            |   ✅    |     ✅ (Users CRUD)      | Đã hoàn thành           |
| `HANGHOA`          |  `V1`  |   ✅   | ✅ (+ Custom + Pageable) |   ✅    |     ✅ (Users CRUD)      | Đã hoàn thành           |
| `HOPDONGTHUEKHO`   |  `V2`  |   ✅   | ✅ (+ Custom + Pageable) |   ✅    |     ✅ (Users CRUD)      | Đã hoàn thành           |
| `NGHIEPVU`         |  `V3`  |   ✅   |      ✅ (+ Custom)       |   ✅    |     ✅ (Users CRUD)      | Đã hoàn thành           |
| `CUNGDUONG`        |  `V3`  |   ✅   |      ✅ (+ Custom)       |   ✅    |     ✅ (Users CRUD)      | Đã hoàn thành           |
| `XE`               |  `V3`  |   ✅   |      ✅ (+ Custom)       |   ✅    |     ✅ (Users CRUD)      | Đã hoàn thành           |
| `NHAPXUAT` (+ CT)  | `V4, V6` |   ✅   | ✅ (+ Custom + Pageable) |   ✅    | ✅ (Users CRUD + Stock + NXT) | Đã hoàn thành           |
| `DONHANG` (+ CT)   |  `V5`  |   ⬜   |            ⬜            |   ⬜    |            ⬜            | Đã xong schema (`V5`)   |
| `DIEUVAN` (+ CT)   |  `V5`  |   ⬜   |            ⬜            |   ⬜    |            ⬜            | Đã xong schema (`V5`)   |
| `DOANHTHU`         |   ⬜   |   ⬜   |            ⬜            |   ⬜    |            ⬜            | Chưa làm                |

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

| Method   | Endpoint                     | Mô tả                                                                                               |
|:---------|:-----------------------------|:----------------------------------------------------------------------------------------------------|
| `GET`    | `/api/admin/users`           | Tìm kiếm động danh sách user `ACTIVE` (lọc theo `username`, `role`, `fullName`, `email`, `phone`)   |
| `GET`    | `/api/admin/users/inactive`  | Tìm kiếm động danh sách user `INACTIVE`                                                             |
| `GET`    | `/api/admin/users/{id}`      | Lấy chi tiết 1 user `ACTIVE` theo `id`                                                              |
| `POST`   | `/api/admin/users`           | Tạo user mới (`201 Created`)                                                                        |
| `PUT`    | `/api/admin/users/{id}`      | Cập nhật thông tin user theo `id`                                                                   |
| `DELETE` | `/api/admin/users/{id}`      | Xóa mềm user (`status = INACTIVE`, `204 No Content`)                                                |

### 5.4. Quản lý Khách hàng (`CustomersApi`)

| Method   | Endpoint                        | Mô tả                                                                                                                                             |
|:---------|:--------------------------------|:--------------------------------------------------------------------------------------------------------------------------------------------------|
| `GET`    | `/api/users/customers`          | Tìm kiếm động + phân trang khách hàng `ACTIVE` (`page=0`, `size=10`, sort theo `maKh ASC`)                                                        |
| `GET`    | `/api/users/customers/inactive` | Tìm kiếm động + phân trang khách hàng `INACTIVE`                                                                                                  |
| `GET`    | `/api/users/customers/{maKh}`   | Lấy chi tiết 1 khách hàng `ACTIVE` theo `maKh`                                                                                                    |
| `POST`   | `/api/users/customers`          | Tạo mới khách hàng (`201 Created`)                                                                                                                |
| `PUT`    | `/api/users/customers/{maKh}`   | Cập nhật thông tin khách hàng theo `maKh`                                                                                                         |
| `DELETE` | `/api/users/customers/{maKh}`   | Xóa mềm khách hàng (`status = INACTIVE`, `204 No Content`)                                                                                        |

### 5.5. Quản lý Nhóm hàng hóa (`ProductGroupsApi`)

| Method   | Endpoint                                  | Mô tả                                                                                                 |
|:---------|:------------------------------------------|:------------------------------------------------------------------------------------------------------|
| `GET`    | `/api/users/product-groups`               | Lấy danh sách nhóm hàng hóa `ACTIVE` (lọc theo `tenNhomHangHoa`)                                      |
| `GET`    | `/api/users/product-groups/inactive`      | Lấy danh sách nhóm hàng hóa `INACTIVE` (lọc theo `tenNhomHangHoa`)                                    |
| `GET`    | `/api/users/product-groups/{id}`          | Lấy chi tiết 1 nhóm hàng hóa `ACTIVE` theo `id`                                                       |
| `POST`   | `/api/users/product-groups`               | Tạo mới nhóm hàng hóa (`201 Created`)                                                                 |
| `PUT`    | `/api/users/product-groups/{id}`          | Cập nhật tên nhóm hàng hóa theo `id`                                                                  |
| `DELETE` | `/api/users/product-groups/{id}`          | Xóa mềm nhóm hàng hóa (`INACTIVE`, chặn nếu còn hàng hóa `ACTIVE`, `204 No Content`)                  |
| `DELETE` | `/api/users/product-groups/{id}/products` | Xóa mềm toàn bộ hàng hóa thuộc nhóm hàng hóa `id` (`204 No Content`)                                  |

### 5.6. Quản lý Hàng hóa (`ProductsApi`)

| Method   | Endpoint                       | Mô tả                                                                                                      |
|:---------|:-------------------------------|:-----------------------------------------------------------------------------------------------------------|
| `GET`    | `/api/users/products`          | Tìm kiếm động + phân trang hàng hóa `ACTIVE` (`page=0`, `size=10`, sort theo `maHangHoa ASC`)              |
| `GET`    | `/api/users/products/inactive` | Tìm kiếm động + phân trang hàng hóa `INACTIVE`                                                             |
| `GET`    | `/api/users/products/{id}`     | Lấy chi tiết 1 hàng hóa `ACTIVE` theo `id`                                                                 |
| `POST`   | `/api/users/products`          | Tạo mới hàng hóa (`201 Created`)                                                                           |
| `PUT`    | `/api/users/products/{id}`     | Cập nhật thông tin hàng hóa theo `id` (chặn gán vào nhóm `INACTIVE`)                                       |
| `DELETE` | `/api/users/products/{id}`     | Xóa mềm hàng hóa (`status = INACTIVE`, `204 No Content`)                                                   |

### 5.7. Quản lý Hợp đồng thuê kho (`ContractsApi`)

| Method   | Endpoint                                | Mô tả                                                                                                      |
|:---------|:----------------------------------------|:-----------------------------------------------------------------------------------------------------------|
| `GET`    | `/api/users/contracts`                  | Tìm kiếm động + phân trang hợp đồng `ACTIVE` (`page=0`, `size=10`, sort theo `id ASC`)                     |
| `GET`    | `/api/users/contracts/inactive`         | Tìm kiếm động + phân trang hợp đồng `INACTIVE`                                                             |
| `GET`    | `/api/users/liquidated-contracts`       | Lấy danh sách hợp đồng đã thanh lý (`ngayThanhLy IS NOT NULL`, có phân trang)                              |
| `GET`    | `/api/users/contracts/{id}`             | Lấy chi tiết 1 hợp đồng `ACTIVE` theo `id`                                                                 |
| `POST`   | `/api/users/contracts`                  | Tạo mới hợp đồng (`201 Created`, kiểm tra trùng `soHopDong` & `maKh` phải `ACTIVE`)                        |
| `PUT`    | `/api/users/contracts/{id}`             | Cập nhật thông tin hợp đồng theo `id`                                                                      |
| `PATCH`  | `/api/users/contracts/{id}/liquidate`   | Thanh lý hợp đồng (truyền query param `ngayThanhLy` chuẩn ISO, đổi `status = INACTIVE`)                    |
| `DELETE` | `/api/users/contracts/{id}`             | Xóa mềm hợp đồng (`status = INACTIVE`, `204 No Content`)                                                   |

### 5.8. Quản lý Nghiệp vụ (`BusinessTypesApi`)

| Method   | Endpoint                                        | Mô tả                                                                        |
|:---------|:------------------------------------------------|:-----------------------------------------------------------------------------|
| `GET`    | `/api/users/business-types`                     | Tìm kiếm động danh sách nghiệp vụ `ACTIVE`                                   |
| `GET`    | `/api/users/business-types/inactive`            | Tìm kiếm động danh sách nghiệp vụ `INACTIVE`                                 |
| `GET`    | `/api/users/business-types/{maNghiepVu}`        | Lấy chi tiết 1 nghiệp vụ `ACTIVE` theo `maNghiepVu`                          |
| `POST`   | `/api/users/business-types`                     | Tạo mới nghiệp vụ (`201 Created`, kiểm tra trùng mã `ACTIVE` / `INACTIVE`)   |
| `PUT`    | `/api/users/business-types/{maNghiepVu}`        | Cập nhật tên nghiệp vụ theo `maNghiepVu`                                     |
| `PATCH`  | `/api/users/business-types/{maNghiepVu}/restore`| Khôi phục nghiệp vụ đã xóa mềm (`INACTIVE` → `ACTIVE`)                       |
| `DELETE` | `/api/users/business-types/{maNghiepVu}`        | Xóa mềm nghiệp vụ (`status = INACTIVE`, `204 No Content`)                    |

### 5.9. Quản lý Cung đường (`RoutesApi`)

| Method   | Endpoint                           | Mô tả                                                               |
|:---------|:-----------------------------------|:--------------------------------------------------------------------|
| `GET`    | `/api/users/routes`                | Tìm kiếm động danh sách cung đường `ACTIVE`                         |
| `GET`    | `/api/users/routes/inactive`       | Tìm kiếm động danh sách cung đường `INACTIVE`                       |
| `GET`    | `/api/users/routes/{id}`           | Lấy chi tiết 1 cung đường `ACTIVE` theo `id`                        |
| `POST`   | `/api/users/routes`                | Tạo mới cung đường (`201 Created`)                                  |
| `PUT`    | `/api/users/routes/{id}`           | Cập nhật thông tin cung đường theo `id`                             |
| `PATCH`  | `/api/users/routes/{id}/restore`   | Khôi phục cung đường đã xóa mềm (`INACTIVE` → `ACTIVE`)             |
| `DELETE` | `/api/users/routes/{id}`           | Xóa mềm cung đường (`status = INACTIVE`, `204 No Content`)          |

### 5.10. Quản lý Xe vận chuyển (`VehiclesApi`)

| Method   | Endpoint                                | Mô tả                                                                      |
|:---------|:----------------------------------------|:---------------------------------------------------------------------------|
| `GET`    | `/api/users/vehicles`                   | Tìm kiếm động danh sách xe `ACTIVE`                                        |
| `GET`    | `/api/users/vehicles/inactive`          | Tìm kiếm động danh sách xe `INACTIVE`                                      |
| `GET`    | `/api/users/vehicles/{soXe}`            | Lấy chi tiết 1 xe `ACTIVE` theo `soXe`                                     |
| `POST`   | `/api/users/vehicles`                   | Tạo mới xe (`201 Created`, kiểm tra trùng `soXe` `ACTIVE` / `INACTIVE`)    |
| `PUT`    | `/api/users/vehicles/{soXe}`            | Cập nhật loại xe / tải trọng theo `soXe`                                   |
| `PATCH`  | `/api/users/vehicles/{soXe}/restore`    | Khôi phục xe đã xóa mềm (`INACTIVE` → `ACTIVE`)                            |
| `DELETE` | `/api/users/vehicles/{soXe}`            | Xóa mềm xe (`status = INACTIVE`, `204 No Content`)                         |

### 5.11. Quản lý Phiếu Nhập / Xuất kho & Tồn kho (`WarehouseSlipsApi`)

| Method   | Endpoint                               | Mô tả                                                                                                                                   |
|:---------|:---------------------------------------|:----------------------------------------------------------------------------------------------------------------------------------------|
| `GET`    | `/api/users/warehouse-slips`           | Tìm kiếm động + phân trang phiếu `ACTIVE` (lọc theo `loai` N/X, `maKh`, `maKhThue`, `tuNgay`, `denNgay`)                                |
| `GET`    | `/api/users/warehouse-slips/inactive`  | Tìm kiếm động + phân trang phiếu `INACTIVE`                                                                                             |
| `GET`    | `/api/users/warehouse-slips/{id}`      | Xem chi tiết 1 phiếu `ACTIVE` kèm danh sách `NHAPXUAT_CHITIET`                                                                          |
| `POST`   | `/api/users/warehouse-slips`           | Tạo phiếu nhập/xuất **Master–Detail** (`201 Created`, check toàn bộ FK `ACTIVE`, check tồn kho khi `loai = 'X'`)                        |
| `PUT`    | `/api/users/warehouse-slips/{id}`      | Cập nhật phiếu **Master–Detail** (chống ghi đè đồng thời bằng **`@Version` Optimistic Locking**, check tồn kho loại trừ phiếu đang sửa) |
| `DELETE` | `/api/users/warehouse-slips/{id}`      | Xóa mềm phiếu (`Detail` trước → `Header` sau, lưu `lyDoHuy`; nếu xóa phiếu `N` sẽ chặn nếu làm âm tồn kho, `204 No Content`)            |
| `GET`    | `/api/users/inventory/stock`           | Tra cứu tồn kho hiện tại theo `maKhThue` & `maHangHoa`                                                                                  |
| `GET`    | `/api/users/reports/nxt`               | Báo cáo **Nhập – Xuất – Tồn** theo `maKhThue`, `tuNgay`, `denNgay` (`tonDauKy`, `nhapTrongKy`, `xuatTrongKy`, `tonCuoiKy`)              |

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
    - `409 Conflict`: `DuplicateResourceException`, `ConflictException`, Optimistic Locking (`@Version`)

---

## 7. Lộ trình & Việc cần làm tiếp (TODO)

### Giai đoạn 1: Các bước nghiệp vụ lõi còn lại *(ưu tiên làm theo thứ tự)*

#### Bước 4. Đơn hàng bán & Điều vận (`DONHANG` → `DIEUVAN`)
- [x] **Flyway:** Đã tạo `V5__create_don_hang_dieu_van.sql` (kèm FK ngược cho `NHAPXUAT` & Indexes).
- [ ] **Nghiệp vụ Đơn hàng:** Tạo đơn, duyệt đơn (`IsDaXuLy`); lúc duyệt tự tính `SLCanMua = max(0, SL - (SLTonKho - SLDonChuaGiao))`.
- [ ] **Nghiệp vụ Điều vận:** Gán `SoXe`, tài xế, `CungDuong`, `CuocPhi` cho các dòng chi tiết đơn đã duyệt; hỗ trợ sinh phiếu xuất kho tương ứng (gắn `DieuVanId` vào `NHAPXUAT`).
- **API dự kiến:**
  - **Đơn hàng (`DONHANG`):**
    - `GET /api/users/orders` — Danh sách đơn hàng + phân trang (lọc theo `maKh`, `isDaXuLy`, khoảng ngày, `status`)
    - `GET /api/users/orders/{id}` — Chi tiết đơn hàng kèm `DONHANG_CHITIET`
    - `POST /api/users/orders` — Tạo đơn hàng (Master–Detail)
    - `PUT /api/users/orders/{id}` — Cập nhật đơn hàng (khi chưa duyệt)
    - `PATCH /api/users/orders/{id}/approve` — Duyệt đơn hàng (`IsDaXuLy = true`) & tự tính `SLCanMua`
    - `DELETE /api/users/orders/{id}` — Xóa mềm / hủy đơn hàng
  - **Điều vận (`DIEUVAN`):**
    - `GET /api/users/dispatches` — Danh sách phiếu điều vận + phân trang
    - `GET /api/users/dispatches/{id}` — Chi tiết phiếu điều vận kèm `DIEUVAN_CHITIET`
    - `POST /api/users/dispatches` — Tạo phiếu điều vận (gán xe, tài xế, cung đường, cước phí)
    - `PUT /api/users/dispatches/{id}` — Cập nhật phiếu điều vận
    - `POST /api/users/dispatches/{id}/generate-export-slip` — Sinh phiếu xuất kho (`NHAPXUAT`) từ phiếu điều vận
    - `DELETE /api/users/dispatches/{id}` — Xóa mềm / hủy phiếu điều vận

#### Bước 5. Doanh thu tháng (`DOANHTHU`)
- [ ] **Flyway:** Tạo `V7__create_doanh_thu.sql` lưu `NamThang`, `MaKHThue`, `MaHopDong`, `PhiThueKho`, `PhiVuotPhamVi`, `PhiNhapXuat`.
- [ ] **Nghiệp vụ:** Chốt doanh thu tháng theo `tuNgay`, `denNgay`, tự tổng hợp 3 khoản:
  1. Tiền thuê kho cố định (`HOPDONGTHUEKHO.GiaThue`).
  2. Phí vượt hạn mức tồn kho (nếu khối lượng tồn trong ngày > `DienTich * KL1MetVuong`).
  3. Phí dịch vụ nhập/xuất dựa trên khối lượng hàng và đơn giá trong hợp đồng.
- **API dự kiến:**
  - `POST /api/admin/revenues/calculate` — Chốt / tính doanh thu tháng theo `tuNgay`, `denNgay` (hoặc `namThang`, tùy chọn `maKh`)
  - `GET /api/admin/revenues` — Tra cứu bảng kê doanh thu (lọc theo `namThang`, `maKhThue`, `maHopDong`, có phân trang)
  - `GET /api/admin/revenues/{id}` — Xem chi tiết 1 bản ghi doanh thu

---

### Giai đoạn 2: Mở rộng nâng cao *(ghi điểm Portfolio / dùng thực tế)*

- [ ] **Audit Log (Lịch sử thay đổi dữ liệu):**
  - Bật **JPA Auditing** (`createdAt`, `updatedAt`, `createdBy`, `updatedBy`).
  - Tạo bảng `AUDIT_LOG` (`tableName`, `action`, `recordId`, `oldValues`, `newValues`, `userId`, `timestamp`) kết hợp **Spring AOP + Async Event** để ghi log ngầm khi tạo/sửa/xóa.
  - **API dự kiến:**
    - `GET /api/admin/audit-logs` — Tra cứu lịch sử thao tác + phân trang (lọc theo `tableName`, `action`, `userId`, khoảng thời gian)
    - `GET /api/admin/audit-logs/{id}` — Xem chi tiết `oldValues` / `newValues` (JSON)

- [ ] **Xuất & Nhập Excel (`Apache POI` / `EasyExcel`):**
  - **API dự kiến:**
    - `GET /api/users/reports/nxt/export` — Xuất file `.xlsx` Báo cáo Nhập – Xuất – Tồn
    - `GET /api/admin/revenues/export` — Xuất file `.xlsx` Bảng kê doanh thu tháng
    - `POST /api/users/products/import` *(Bonus)* — Import hàng loạt hàng hóa từ file `.xlsx`
    - `POST /api/users/customers/import` *(Bonus)* — Import hàng loạt khách hàng từ file `.xlsx`

- [ ] **Mở rộng nhỏ khác *(nếu còn thời gian)*:**
  - **Upload file / chứng từ** (ảnh phiếu giao hàng, bản scan hợp đồng — lưu UUID + URL):
    - `POST /api/users/files/upload` — Upload file, trả về URL/key
    - `GET /api/users/files/{fileName}` — Tải / xem file chứng từ
  - **Refresh Token & Logout chuẩn hơn:**
    - `POST /api/auth/refresh` — Cấp lại Access Token từ Refresh Token
    - `POST /api/auth/logout` — Thu hồi Refresh Token
  - **Dashboard thống kê Admin:**
    - `GET /api/admin/dashboard/summary` — Tổng hợp nhanh: hợp đồng sắp hết hạn, tổng tồn kho hiện tại, doanh thu tháng hiện tại

---

### Giai đoạn 3: Hoàn thiện & Đóng gói dự án

- [ ] **Viết Unit Test (`JUnit 5` + `Mockito`):** Tập trung test các hàm nghiệp vụ cốt lõi (check tồn kho khi xuất, tính `SLCanMua`, tính doanh thu & phí vượt hạn mức, ràng buộc xóa mềm).
- [ ] **Hoàn thiện triển khai:** Bổ sung `Dockerfile` / `docker-compose.yml` (SQL Server + Spring Boot) và hướng dẫn chạy Docker vào `README.md`.
