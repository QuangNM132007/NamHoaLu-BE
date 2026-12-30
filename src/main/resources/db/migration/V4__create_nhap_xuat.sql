CREATE TABLE NHAPXUAT
(
    Id             NVARCHAR(50)   NOT NULL,
    SCT            NVARCHAR(50)   NULL,
    Loai           NVARCHAR(250)  NOT NULL, -- 'N' (Nhập) hoặc 'X' (Xuất)
    Ngay           DATETIME2      NOT NULL,
    MaKHThue       NVARCHAR(10)   NOT NULL, -- Chủ hàng thuê kho (tính tồn & doanh thu)
    MaKH           NVARCHAR(10)   NULL,     -- Đối tác giao/nhận hàng
    MaHDThueKho    INT            NOT NULL,
    MaNghiepVu     NVARCHAR(50)   NOT NULL,
    NoiNhanHang    NVARCHAR(250)  NULL,
    NoiDung        NVARCHAR(MAX)  NULL,
    SoXe           NVARCHAR(50)   NULL,
    CungDuongId    INT            NULL,
    CuocPhi        DECIMAL(18, 2) NULL,
    GiaoThang      BIT            NOT NULL
        CONSTRAINT DF_NHAPXUAT_GiaoThang DEFAULT 0,
    IsKhoDaXacNhan BIT            NOT NULL
        CONSTRAINT DF_NHAPXUAT_KhoXacNhan DEFAULT 0,
    DonHangId      NVARCHAR(50)   NULL,     -- Sẽ gắn FK ở V5
    DieuVanId      NVARCHAR(50)   NULL,     -- Sẽ gắn FK ở V5
    LyDoHuy        NVARCHAR(MAX)  NULL,
    Status         NVARCHAR(20)   NOT NULL
        CONSTRAINT DF_NHAPXUAT_Status DEFAULT 'ACTIVE',
    CreatedDate    DATETIME2      NULL,

    CONSTRAINT PK_NHAPXUAT PRIMARY KEY (Id),
    CONSTRAINT CK_NHAPXUAT_Loai CHECK (Loai IN ('N', 'X')),
    CONSTRAINT CK_NHAPXUAT_Status CHECK (Status IN ('ACTIVE', 'INACTIVE')),
    CONSTRAINT FK_NHAPXUAT_KHThue FOREIGN KEY (MaKHThue) REFERENCES KHACHHANG (MaKH),
    CONSTRAINT FK_NHAPXUAT_KH FOREIGN KEY (MaKH) REFERENCES KHACHHANG (MaKH),
    CONSTRAINT FK_NHAPXUAT_HopDong FOREIGN KEY (MaHDThueKho) REFERENCES HOPDONGTHUEKHO (id),
    CONSTRAINT FK_NHAPXUAT_NghiepVu FOREIGN KEY (MaNghiepVu) REFERENCES NGHIEPVU (MaNghiepVu),
    CONSTRAINT FK_NHAPXUAT_Xe FOREIGN KEY (SoXe) REFERENCES XE (SoXe),
    CONSTRAINT FK_NHAPXUAT_CungDuong FOREIGN KEY (CungDuongId) REFERENCES CUNGDUONG (id)
);

CREATE TABLE NHAPXUAT_CHITIET
(
    Id               INT IDENTITY (1, 1) NOT NULL,
    NhapXuatId       NVARCHAR(50)        NOT NULL,
    MaHH             INT                 NOT NULL,
    SL               DECIMAL(18, 2)      NOT NULL, -- Số lượng (dùng tính tồn & NXT)
    KL               DECIMAL(18, 2)      NULL,     -- Khối lượng (dùng tính phí vượt hạn mức / bốc xếp)
    DG               DECIMAL(18, 2)      NULL,     -- Đơn giá hàng
    DGBX             DECIMAL(18, 2)      NULL,     -- Đơn giá bốc xếp
    QuyCach          NVARCHAR(250)       NULL,
    SoKien           INT                 NULL,
    ChiTietDonHangId INT                 NULL,     -- Sẽ gắn FK ở V5
    DieuVanChiTietId INT                 NULL,     -- Sẽ gắn FK ở V5
    Status           NVARCHAR(20)        NOT NULL
        CONSTRAINT DF_NHAPXUAT_CT_Status DEFAULT 'ACTIVE',
    CreatedDate      DATETIME2           NOT NULL,

    CONSTRAINT PK_NHAPXUAT_CHITIET PRIMARY KEY (Id),
    CONSTRAINT CK_NHAPXUAT_CT_SL CHECK (SL > 0),
    CONSTRAINT CK_NHAPXUAT_CT_Status CHECK (Status IN ('ACTIVE', 'INACTIVE')),
    CONSTRAINT FK_NHAPXUAT_CT_Header FOREIGN KEY (NhapXuatId) REFERENCES NHAPXUAT (Id),
    CONSTRAINT FK_NHAPXUAT_CT_HangHoa FOREIGN KEY (MaHH) REFERENCES HANGHOA (MaHangHoa)
);