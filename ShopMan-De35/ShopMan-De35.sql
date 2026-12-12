-- ShopMan-De35 | MySQL 8.0.16+ | Chạy trong một schema trống.
CREATE TABLE tblKhachHang (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    hoTen VARCHAR(120) NOT NULL,
    dienThoai VARCHAR(120) NOT NULL,
    diaChi VARCHAR(120) NOT NULL,
    UNIQUE (dienThoai)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE tblDonHang (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    khachId BIGINT NOT NULL,
    ngayDat DATETIME NOT NULL,
    ngayXuat DATETIME NULL,
    trangThai VARCHAR(120) NOT NULL,
    tongTien BIGINT NOT NULL,
    CHECK (trangThai IN ('CHUA_XUAT','DA_XUAT')),
    CHECK (tongTien >= 0),
    CHECK (trangThai <> 'DA_XUAT' OR ngayXuat IS NOT NULL)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE tblDongDon (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    donId BIGINT NOT NULL,
    hangId BIGINT NOT NULL,
    soLuong INT NOT NULL,
    donGiaBan BIGINT NOT NULL,
    UNIQUE (donId, hangId),
    CHECK (soLuong > 0),
    CHECK (donGiaBan >= 0)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE tblMatHang (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    ten VARCHAR(120) NOT NULL,
    donGia BIGINT NOT NULL,
    CHECK (donGia >= 0)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

ALTER TABLE tblDonHang ADD FOREIGN KEY (khachId) REFERENCES tblKhachHang(id);
ALTER TABLE tblDongDon ADD FOREIGN KEY (donId) REFERENCES tblDonHang(id) ON DELETE CASCADE;
ALTER TABLE tblDongDon ADD FOREIGN KEY (hangId) REFERENCES tblMatHang(id);

-- BEGIN REPORT VIEWS
CREATE VIEW vDonDaXuat AS SELECT id AS donId,khachId,ngayXuat,tongTien FROM tblDonHang WHERE trangThai='DA_XUAT';
CREATE VIEW vDongDaXuat AS SELECT d.id AS dongId,d.donId,d.hangId,h.khachId,h.ngayXuat,d.soLuong,d.donGiaBan,d.soLuong*d.donGiaBan AS thanhTien FROM tblDongDon d JOIN vDonDaXuat h ON h.donId=d.donId;
