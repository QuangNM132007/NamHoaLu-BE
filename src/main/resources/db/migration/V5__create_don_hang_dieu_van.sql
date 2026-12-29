-- =====================================================================
-- V5__create_don_hang_dieu_van.sql
-- Cụm Đơn hàng (Sales Order) & Điều vận (Dispatch) + Gắn FK cho NHAPXUAT
-- =====================================================================

-- 1. Đơn hàng (Master)
CREATE TABLE DONHANG
(
    Id           NVARCHAR(50)  NOT NULL,
    SCT          NVARCHAR(50)  NOT NULL, -- Số chứng từ
    Ngay         DATETIME2     NOT NULL,
    MaKH         NVARCHAR(10)  NOT NULL,
    NoiNhanHang  NVARCHAR(250) NULL,
    NgayNhanHang DATETIME2     NULL,
    NoiDung      NVARCHAR(MAX) NULL,
    IsDaXuLy     BIT           NOT NULL
        CONSTRAINT DF_DONHANG_DaXuLy DEFAULT 0,
    UserId       INT           NULL,     -- Trỏ về USERS.id (có thể NULL nếu chưa cần)
    Status       NVARCHAR(20)  NOT NULL
        CONSTRAINT DF_DONHANG_Status DEFAULT N'ACTIVE',
    CreatedDate  DATETIME2     NULL,

    CONSTRAINT PK_DONHANG_ID PRIMARY KEY (Id),
    CONSTRAINT FK_DONHANG_KHACHHANG FOREIGN KEY (MaKH) REFERENCES KHACHHANG (MaKH),
    CONSTRAINT FK_DONHANG_USER FOREIGN KEY (UserId) REFERENCES USERS (id),
    CONSTRAINT CK_DONHANG_Status CHECK (Status IN (N'ACTIVE', N'INACTIVE'))
);

-- 2. Chi tiết đơn hàng (Detail)
CREATE TABLE DONHANG_CHITIET
(
    Id               INT IDENTITY (1,1) NOT NULL,
    DonHangId        NVARCHAR(50)       NOT NULL,
    MaHH             INT                NOT NULL,
    SL               DECIMAL(18, 2)     NOT NULL,
    SLTonKho         DECIMAL(18, 2)     NOT NULL
        CONSTRAINT DF_DHCT_SLTonKho DEFAULT 0,
    SLDonChuaGiao    DECIMAL(18, 2)     NOT NULL
        CONSTRAINT DF_DHCT_SLDonChuaGiao DEFAULT 0,
    SLCanMuaChuaNhap DECIMAL(18, 2)     NOT NULL
        CONSTRAINT DF_DHCT_SLCanMuaChuaNhap DEFAULT 0,
    SLCanMua         DECIMAL(18, 2)     NOT NULL
        CONSTRAINT DF_DHCT_SLCanMua DEFAULT 0,
    -- Phân bổ nguồn giao
    SLLayTuKho       DECIMAL(18, 2)     NOT NULL
        CONSTRAINT DF_DHCT_SLLayTuKho DEFAULT 0,
    SLLayTuNCC       DECIMAL(18, 2)     NOT NULL
        CONSTRAINT DF_DHCT_SLLayTuNCC DEFAULT 0,
    MaNCC            NVARCHAR(10)       NULL,
    -- Giá & hủy dòng
    DGBX             DECIMAL(18, 2)     NOT NULL -- Đơn Giá Bốc Xếp
        CONSTRAINT DF_DHCT_DGBX DEFAULT 0,
    GiaBan           DECIMAL(18, 2)     NOT NULL
        CONSTRAINT DF_DHCT_GiaBan DEFAULT 0,
    GiaMua           DECIMAL(18, 2)     NOT NULL
        CONSTRAINT DF_DHCT_GiaMua DEFAULT 0,
    LyDoHuy          NVARCHAR(MAX)      NULL,
    Status           NVARCHAR(20)       NOT NULL
        CONSTRAINT DF_DHCT_Status DEFAULT N'ACTIVE',

    CONSTRAINT PK_DONHANG_CHITIET PRIMARY KEY (Id),
    CONSTRAINT FK_DHCT_DONHANG FOREIGN KEY (DonHangId) REFERENCES DONHANG (Id),
    CONSTRAINT FK_DHCT_HANGHOA FOREIGN KEY (MaHH) REFERENCES HANGHOA (MaHangHoa),
    CONSTRAINT FK_DHCT_NCC FOREIGN KEY (MaNCC) REFERENCES KHACHHANG (MaKH),
    CONSTRAINT CK_DHCT_SL CHECK (SL > 0),
    CONSTRAINT CK_DHCT_Status CHECK (Status IN (N'ACTIVE', N'INACTIVE'))
);

-- 3. Điều vận (Master - Chuyến xe giao hàng)
-- Bảng KHACHHANG bao gồm: Khách hàng / công ty mua hàng / Nhân viên giao hàng / tài xế
CREATE TABLE DIEUVAN
(
    Id             NVARCHAR(50)   NOT NULL,
    SCT            NVARCHAR(50)   NOT NULL,
    Ngay           DATETIME2      NOT NULL,
    MaNVGH1        NVARCHAR(10)   NULL, -- Nhân viên giao hàng 1 (FK -> KHACHHANG)
    MaNVGH2        NVARCHAR(10)   NULL, -- Nhân viên giao hàng 2 (FK -> KHACHHANG)
    SoXe           NVARCHAR(50)   NULL,
    TaiXe          NVARCHAR(10)   NULL, -- Tài xế (FK -> KHACHHANG)
    LoTrinh        NVARCHAR(250)  NULL,
    NoiDung        NVARCHAR(MAX)  NULL,
    CungDuongId    INT            NULL,
    CuocPhi        DECIMAL(18, 2) NOT NULL
        CONSTRAINT DF_DIEUVAN_CuocPhi DEFAULT 0,
    GhiChu         NVARCHAR(MAX)  NULL,
    MaKHThueVC     NVARCHAR(10)   NULL, -- Khách hàng thuê vận chuyển
    LyDoHuy        NVARCHAR(MAX)  NULL,
    HuyLuonDonHang BIT            NOT NULL
        CONSTRAINT DF_DIEUVAN_HuyDon DEFAULT 0,
    KhongGiaoHang  BIT            NOT NULL
        CONSTRAINT DF_DIEUVAN_KhongGiao DEFAULT 0,
    Status         NVARCHAR(20)   NOT NULL
        CONSTRAINT DF_DIEUVAN_Status DEFAULT N'ACTIVE',
    CreatedDate    DATETIME2      NULL,

    CONSTRAINT PK_DIEUVAN PRIMARY KEY (Id),
    CONSTRAINT FK_DIEUVAN_NVGH1 FOREIGN KEY (MaNVGH1) REFERENCES KHACHHANG (MaKH),
    CONSTRAINT FK_DIEUVAN_NVGH2 FOREIGN KEY (MaNVGH2) REFERENCES KHACHHANG (MaKH),
    CONSTRAINT FK_DIEUVAN_TAIXE FOREIGN KEY (TaiXe) REFERENCES KHACHHANG (MaKH),
    CONSTRAINT FK_DIEUVAN_KHTHUEVC FOREIGN KEY (MaKHThueVC) REFERENCES KHACHHANG (MaKH),
    CONSTRAINT FK_DIEUVAN_XE FOREIGN KEY (SoXe) REFERENCES XE (SoXe),
    CONSTRAINT FK_DIEUVAN_CUNGDUONG FOREIGN KEY (CungDuongId) REFERENCES CUNGDUONG (id),
    CONSTRAINT CK_DIEUVAN_CuocPhi CHECK (CuocPhi >= 0),
    CONSTRAINT CK_DIEUVAN_Status CHECK (Status IN (N'ACTIVE', N'INACTIVE'))
);

-- 4. Chi tiết điều vận (Detail)
CREATE TABLE DIEUVAN_CHITIET
(
    Id                     INT IDENTITY (1,1) NOT NULL,
    DieuVanId              NVARCHAR(50)       NOT NULL,
    DonHangChiTietId       INT                NOT NULL,
    BackupDonHangChiTietId INT                NULL,

    CONSTRAINT PK_DIEUVAN_CHITIET PRIMARY KEY (Id),
    CONSTRAINT FK_DVCT_DIEUVAN FOREIGN KEY (DieuVanId) REFERENCES DIEUVAN (Id),
    CONSTRAINT FK_DVCT_DONHANGCT FOREIGN KEY (DonHangChiTietId) REFERENCES DONHANG_CHITIET (Id)
);

-- =====================================================================
-- 5. Gắn các FK còn chờ ở bảng NHAPXUAT & NHAPXUAT_CHITIET (từ V4)
-- =====================================================================
ALTER TABLE NHAPXUAT
    ADD CONSTRAINT FK_NHAPXUAT_DONHANG FOREIGN KEY (DonHangId) REFERENCES DONHANG (Id),
        CONSTRAINT FK_NHAPXUAT_DIEUVAN FOREIGN KEY (DieuVanId) REFERENCES DIEUVAN (Id);

ALTER TABLE NHAPXUAT_CHITIET
    ADD CONSTRAINT FK_NHAPXUAT_CT_DONHANGCT FOREIGN KEY (ChiTietDonHangId) REFERENCES DONHANG_CHITIET (Id),
        CONSTRAINT FK_NHAPXUAT_CT_DIEUVANCT FOREIGN KEY (DieuVanChiTietId) REFERENCES DIEUVAN_CHITIET (Id);

-- =====================================================================
-- 6. Indexes hỗ trợ tính nhu cầu mua & báo cáo
-- =====================================================================
CREATE INDEX IX_DONHANG_MaKH_Ngay ON DONHANG (MaKH, Ngay);
CREATE INDEX IX_DONHANG_IsDaXuLy ON DONHANG (IsDaXuLy);
CREATE INDEX IX_DHCT_DonHangId ON DONHANG_CHITIET (DonHangId);
CREATE INDEX IX_DHCT_MaHH ON DONHANG_CHITIET (MaHH);

CREATE INDEX IX_DIEUVAN_Ngay ON DIEUVAN (Ngay);
CREATE INDEX IX_DIEUVAN_CungDuongId ON DIEUVAN (CungDuongId);
CREATE INDEX IX_DVCT_DieuVanId ON DIEUVAN_CHITIET (DieuVanId);
CREATE INDEX IX_DVCT_DonHangChiTietId ON DIEUVAN_CHITIET (DonHangChiTietId);