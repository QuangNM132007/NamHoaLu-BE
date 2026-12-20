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


INSERT INTO KHACHHANG (MaKH, TenKH, DiaChi, MST, DienThoai, DaiDien, CCCD, CreatedDate)
VALUES (N'KH0001',
        N'Công ty TNHH Hóa chất Công nghiệp Phương Nam',
        N'Lô B12, KCN Hiệp Phước, Huyện Nhà Bè, TP. Hồ Chí Minh',
        N'0314589210',
        N'02838734512',
        N'Trần Minh Hoàng',
        N'079082004512',
        '2025-01-15 08:30:00'),
       (N'KH0002',
        N'Công ty Cổ phần Dung môi & Hóa chất Miền Đông',
        N'Đường số 8, KCN Biên Hòa 1, TP. Biên Hòa, Đồng Nai',
        N'3602487195',
        N'02513891234',
        N'Nguyễn Thị Thu Thảo',
        N'075185009821',
        '2025-02-10 09:15:20'),
       (N'KH0003',
        N'Công ty TNHH Thương mại Hóa chất Việt Hàn',
        N'Số 45 Nguyễn Văn Linh, Phường Tân Phú, Quận 7, TP. Hồ Chí Minh',
        N'0316920481',
        N'0908451290',
        N'Lê Quốc Bảo',
        N'079079012345',
        '2025-03-05 14:20:00'),
       (N'KH0004',
        N'Công ty TNHH Phân bón và Hóa chất Nông nghiệp Đại Lộc',
        N'KCN Tân Đức, Xã Đức Hòa Hạ, Huyện Đức Hòa, Long An',
        N'1101854329',
        N'02723765890',
        N'Phạm Văn Dũng',
        N'080076003419',
        '2025-04-18 10:05:45'),
       (N'KH0005',
        N'Công ty Cổ phần Xuất nhập khẩu Hóa chất Sài Gòn Chem',
        N'Tầng 5, Tòa nhà 120 Huỳnh Tấn Phát, Quận 7, TP. Hồ Chí Minh',
        N'0309812456',
        N'02837718902',
        N'Đặng Hoàng Nam',
        N'079088007654',
        '2025-06-22 16:40:10'),
       (N'KH0006',
        N'Công ty TNHH Hóa chất Xử lý Nước An Bình',
        N'Đại lộ Bình Dương, Phường Thuận Giao, TP. Thuận An, Bình Dương',
        N'3702918340',
        N'0913782910',
        N'Vũ Thị Mai Lan',
        N'074190005128',
        '2025-08-01 08:00:00'),
       (N'KH0007',
        N'Hộ Kinh Doanh Hóa Chất Tân Tiến',
        N'118 Đường số 10, Khu dân cư Trung Sơn, Huyện Bình Chánh, TP. HCM',
        N'8451920381',
        N'0938112233',
        N'Huỳnh Tấn Phát',
        N'079084001122',
        '2025-09-12 11:10:00'),
       (N'KH0008',
        N'Công ty TNHH Hóa chất Dệt nhuộm Á Châu',
        N'Lô D4, KCN Tân Tạo, Quận Bình Tân, TP. Hồ Chí Minh',
        N'0312098765',
        N'02837541298',
        N'Ngô Thanh Tùng',
        N'079081009988',
        '2025-11-03 15:50:30');

-- 1. Dữ liệu bảng NHOMHANGHOA (MaNhomHangHoa tự tăng từ 1 -> 5)
INSERT INTO NHOMHANGHOA (TenNhomHangHoa) VALUES
                                             (N'Hóa chất công nghiệp & Dung môi'),
                                             (N'Hạt nhựa nguyên sinh & Bao bì'),
                                             (N'Vật liệu xây dựng & Thép cuộn'),
                                             (N'Thiết bị điện & Máy móc công nghiệp'),
                                             (N'Hàng tiêu dùng & Phụ kiện kho vận');


-- 2. Dữ liệu bảng HANGHOA (Đầy đủ kích thước Dài x Rộng x Cao (cm), Khối lượng (kg), Giá (VNĐ))
INSERT INTO HANGHOA (TenHH, dvt, Dai, Rong, Cao, KhoiLuong, Gia, MaNhomHangHoa) VALUES
                                                                                    (N'Axit Sunfuric H2SO4 98% (Phuy 200L)', N'Phuy', 58.00, 58.00, 90.00, 250.00, 3200000.00, 1),
                                                                                    (N'Dung môi Acetone công nghiệp (Can 30L)', N'Can', 30.00, 25.00, 42.00, 25.50, 950000.00, 1),
                                                                                    (N'Xút vảy NaOH 99% (Bao 25kg)', N'Bao', 60.00, 40.00, 15.00, 25.00, 480000.00, 1),
                                                                                    (N'Hạt nhựa PP nguyên sinh T3034', N'Bao', 75.00, 45.00, 18.00, 25.00, 720000.00, 2),
                                                                                    (N'Hạt nhựa HDPE thổi chai', N'Bao', 75.00, 45.00, 18.00, 25.00, 760000.00, 2),
                                                                                    (N'Màng co PE quấn Pallet 50cm (Cuộn 4kg)', N'Cuộn', 50.00, 14.00, 14.00, 4.00, 185000.00, 2),
                                                                                    (N'Thép cuộn cán nóng HRC (Cuộn tiêu chuẩn)', N'Cuộn', 120.00, 120.00, 125.00, 1500.00, 22500000.00, 3),
                                                                                    (N'Gạch men lát nền 60x60 (Thùng 4 viên)', N'Thùng', 62.00, 62.00, 4.50, 28.00, 210000.00, 3),
                                                                                    (N'Động cơ điện 3 pha 5.5kW VTC', N'Cái', 48.00, 32.00, 35.00, 46.00, 5400000.00, 4),
                                                                                    (N'Biến tần công nghiệp 7.5kW 380V', N'Bộ', 32.00, 22.00, 20.00, 6.50, 6800000.00, 4),
                                                                                    (N'Thùng carton 5 lớp sóng BC (60x40x40)', N'Cái', 60.00, 40.00, 40.00, 1.20, 24000.00, 5),
                                                                                    (N'Nước tẩy rửa sàn công nghiệp (Can 20L)', N'Can', 29.00, 24.00, 38.00, 21.00, 350000.00, 5);




