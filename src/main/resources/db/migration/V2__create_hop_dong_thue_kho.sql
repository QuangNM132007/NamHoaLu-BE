create table HOPDONGTHUEKHO
(
    id                   int            not null identity (1,1),
    So                   nvarchar(250)  not null,
    Ngay                 datetime2,
    MaKH                 nvarchar(10)   not null,
    NoiDung              nvarchar(max),
    DienTich             decimal(18, 2) not null,
    KL1MetVuong          decimal(18, 2) not null,
    GiaThue              decimal(18, 2) not null,
    GiaThueVuot1MetVuong decimal(18, 2) not null,
    ChiPhiNhap           decimal(18, 2) not null,
    ChiPhiXuat           decimal(18, 2) not null,
    TuNgay               datetime2,
    DenNgay              datetime2,
    NgayThanhLy          datetime2,
    status               NVARCHAR(20)   NOT NULL
        CONSTRAINT DF_HOPDONGTHUEKHO_STATUS DEFAULT N'ACTIVE',
    constraint PK_HOPDONGTHUEKHO_ID primary key (id),
    constraint FK_HOPDONGTHUEKHO_MAKH foreign key (MaKH) references KHACHHANG (MaKH),
    CONSTRAINT CHK_HOPDONG_NGAY CHECK (DenNgay >= TuNgay),
    CONSTRAINT CHK_HOPDONG_GIATRI CHECK (
        DienTich >= 0 AND KL1MetVuong >= 0 AND GiaThue >= 0
            AND GiaThueVuot1MetVuong >= 0 AND ChiPhiNhap >= 0 AND ChiPhiXuat >= 0
        )
)