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
| `HANGHOA`        |   ✅   | ✅ (+ Custom + Pageable) |                      ✅                      |     ✅ (Users CRUD)      | Đã hoàn thành                               |
| `HOPDONGTHUEKHO` |   ✅   | ✅ (+ Custom + Pageable) |                      ✅                      |     ✅ (Users CRUD)      | Đã hoàn thành                               |
| `NGHIEPVU`       |   ✅   |      ✅ (+ Custom)       |                      ✅                      |     ✅ (Users CRUD)      | Đã hoàn thành                               |
| `CUNGDUONG`      |   ✅   |      ✅ (+ Custom)       |                      ✅                      |     ✅ (Users CRUD)      | Đã hoàn thành                               |
| `XE`             |   ✅   |      ✅ (+ Custom)       |                      ✅                      |     ✅ (Users CRUD)      | Đã hoàn thành                               |
| `HANGHOAKHAC`    |   ⬜   |            ⬜            |                      ⬜                      |            ⬜            | Chưa làm                                    |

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

## 7. Lộ trình & Việc cần làm tiếp (TODO)

### Giai đoạn 1: Các bước nghiệp vụ lõi còn lại *(ưu tiên làm theo thứ tự)*

#### Bước 3. Phiếu Nhập / Xuất kho (`NHAPXUAT` + `NHAPXUAT_CHITIET`) *(quan trọng nhất)*
- [ ] **Flyway:** Tạo `V4__create_nhap_xuat.sql` tạo bảng header `NHAPXUAT` (FK: `KHACHHANG`, `HOPDONGTHUEKHO`, `NGHIEPVU`) và `NHAPXUAT_CHITIET` (FK: `NHAPXUAT`, `HANGHOA`).
- [ ] **Nghiệp vụ:**
  - Tạo/sửa phiếu **Master–Detail** trong `@Transactional` (lưu header + danh sách chi tiết cùng lúc).
  - **Check tồn kho khi xuất (`Loai = 'X'`):** Tính tổng `SL nhập - SL xuất` của khách đó trong kho; vượt tồn → ném `BadRequestException`.
  - **Báo cáo Nhập – Xuất – Tồn (NXT):** Nhận `tuNgay`, `denNgay`, `maKh` → trả tồn đầu kỳ, nhập trong kỳ, xuất trong kỳ, tồn cuối kỳ (thay cho `fn_11`, `fn_12` cũ).
- **API dự kiến:**
  - `GET /api/users/warehouse-slips` — Tìm kiếm động + phân trang (lọc theo `loai` N/X, `maKh`, `maHopDong`, khoảng ngày, `status`)
  - `GET /api/users/warehouse-slips/{id}` — Xem chi tiết phiếu kèm danh sách `NHAPXUAT_CHITIET`
  - `POST /api/users/warehouse-slips` — Tạo phiếu nhập/xuất kho (Master–Detail, có check tồn nếu là phiếu xuất)
  - `PUT /api/users/warehouse-slips/{id}` — Cập nhật phiếu nhập/xuất kho (có tính lại & check tồn kho)
  - `DELETE /api/users/warehouse-slips/{id}` — Xóa mềm / hủy phiếu kho
  - `GET /api/users/inventory/stock` — Tra cứu tồn kho hiện tại theo `maKh`, `maHangHoa`
  - `GET /api/users/reports/nxt` — Báo cáo Nhập – Xuất – Tồn theo `tuNgay`, `denNgay`, `maKh`

#### Bước 4. Đơn hàng bán & Điều vận (`DONHANG` → `DIEUVAN`)
- [ ] **Flyway:** Tạo `V5__create_don_hang_dieu_van.sql` cho `DONHANG`, `DONHANG_CHITIET`, `DIEUVAN`, `DIEUVAN_CHITIET`.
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
- [ ] **Flyway:** Tạo `V6__create_doanh_thu.sql` lưu `NamThang`, `MaKHThue`, `MaHopDong`, `PhiThueKho`, `PhiVuotPhamVi`, `PhiNhapXuat`.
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
- [ ] **Hoàn thiện tài liệu & triển khai:** Bổ sung sơ đồ **ERD** + hướng dẫn chạy **Docker Compose / Flyway** vào `README.md`.
