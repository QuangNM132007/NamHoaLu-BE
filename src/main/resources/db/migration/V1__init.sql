-- db NAMHOALU được tạo sẵn rồi.
CREATE TABLE USERS (
    id         INT           NOT NULL IDENTITY(1,1),
    username   NVARCHAR(255) NOT NULL,
    password   NVARCHAR(255) NOT NULL,
    role       NVARCHAR(50)  NOT NULL,
    full_name  NVARCHAR(255),
    email      NVARCHAR(255) NOT NULL,
    phone      NVARCHAR(50),
    created_at DATETIME2     NOT NULL,
    updated_at DATETIME2,
    status     NVARCHAR(20)  NOT NULL CONSTRAINT DF_USERS_STATUS DEFAULT N'ACTIVE',
    CONSTRAINT PK_USERS_ID PRIMARY KEY (id),
    CONSTRAINT UQ_USERS_EMAIL UNIQUE (email)
);



CREATE TABLE KHACHHANG (
    MaKH        NVARCHAR(10)  NOT NULL,
    TenKH       NVARCHAR(150) NOT NULL,
    DiaChi      NVARCHAR(150),
    MST         NVARCHAR(20),
    DienThoai   NVARCHAR(50),
    DaiDien     NVARCHAR(50),
    CCCD        NVARCHAR(20),
    CreatedDate DATETIME2     NOT NULL,
    status      NVARCHAR(20)  NOT NULL CONSTRAINT DF_KHACHHANG_STATUS DEFAULT N'ACTIVE',
    CONSTRAINT PK_KHACHHANG_MAKH PRIMARY KEY (MaKH)
);

CREATE TABLE NHOMHANGHOA (
    MaNhomHangHoa  INT           NOT NULL IDENTITY(1,1),
    TenNhomHangHoa NVARCHAR(250),
    status         NVARCHAR(20)  NOT NULL CONSTRAINT DF_NHOMHANGHOA_STATUS DEFAULT N'ACTIVE',
    CONSTRAINT PK_NHOMHANGHOA_ID PRIMARY KEY (MaNhomHangHoa)
);

CREATE TABLE HANGHOA (
    MaHangHoa     INT            NOT NULL IDENTITY(1,1),
    TenHH         NVARCHAR(250)  NOT NULL,
    dvt           NVARCHAR(250),
    Dai           DECIMAL(18, 2),
    Rong          DECIMAL(18, 2),
    Cao           DECIMAL(18, 2),
    KhoiLuong     DECIMAL(18, 2),
    Gia           DECIMAL(18, 2),
    MaNhomHangHoa INT            NOT NULL,
    status        NVARCHAR(20)   NOT NULL CONSTRAINT DF_HANGHOA_STATUS DEFAULT N'ACTIVE',
    CONSTRAINT PK_HANGHOA_MAHANGHOA PRIMARY KEY (MaHangHoa),
    CONSTRAINT FK_HANGHOA_MANHOMHANGHOA FOREIGN KEY (MaNhomHangHoa) REFERENCES NHOMHANGHOA (MaNhomHangHoa)
);

-- Không làm vậy được vì sẽ lộ khi push lên github, cách giải quyết: dùng CommandLineRunner
-- INSERT INTO USERS (username, password, role, full_name, email, phone, created_at, updated_at, status)
-- VALUES (N'admin',
--         N'$2a$10$F20.7mphLlEZp4hed2bf.uHTzo491sydg73g9OdJRrlQVtKL1luOi', -- Mật khẩu: 123456 (BCrypt)
--         N'ADMIN',
--         N'Quản Trị Viên Hệ Thống',
--         N'admin@namhoalu.com',
--         N'0901234567',
--         SYSDATETIME(),
--         NULL,
--         N'ACTIVE');





