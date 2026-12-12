-- RestMan-De24 | MySQL 8.0.16+ | Chạy trong một schema trống.
CREATE TABLE tblKhachHang (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    hoTen VARCHAR(120) NOT NULL,
    dienThoai VARCHAR(120) NOT NULL,
    UNIQUE (dienThoai)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE tblDatBan (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    khachId BIGINT NOT NULL,
    tenKhach VARCHAR(120) NOT NULL,
    dienThoai VARCHAR(120) NOT NULL,
    soBan VARCHAR(120) NOT NULL,
    gioHen DATETIME NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE tblHoaDon (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    datBanId BIGINT NOT NULL,
    ngayLap DATETIME NOT NULL,
    trangThai VARCHAR(120) NOT NULL,
    ngayThu DATETIME NULL,
    tongTien BIGINT NOT NULL,
    UNIQUE (datBanId),
    CHECK (trangThai IN ('XAC_NHAN','DA_THANH_TOAN')),
    CHECK (tongTien >= 0),
    CHECK (trangThai <> 'DA_THANH_TOAN' OR ngayThu IS NOT NULL)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE tblPhieuGoi (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    datBanId BIGINT NOT NULL,
    thoiDiem DATETIME NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE tblDongGoi (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    phieuId BIGINT NOT NULL,
    monId BIGINT NOT NULL,
    soLuong INT NOT NULL,
    donGiaChot BIGINT NOT NULL,
    UNIQUE (phieuId, monId),
    CHECK (soLuong > 0),
    CHECK (donGiaChot >= 0)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE tblMonAn (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    ten VARCHAR(120) NOT NULL,
    theLoai VARCHAR(120) NOT NULL,
    donGia BIGINT NOT NULL,
    CHECK (donGia >= 0)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

ALTER TABLE tblDatBan ADD FOREIGN KEY (khachId) REFERENCES tblKhachHang(id);
ALTER TABLE tblHoaDon ADD FOREIGN KEY (datBanId) REFERENCES tblDatBan(id);
ALTER TABLE tblPhieuGoi ADD FOREIGN KEY (datBanId) REFERENCES tblDatBan(id);
ALTER TABLE tblDongGoi ADD FOREIGN KEY (phieuId) REFERENCES tblPhieuGoi(id) ON DELETE CASCADE;
ALTER TABLE tblDongGoi ADD FOREIGN KEY (monId) REFERENCES tblMonAn(id);

-- BEGIN REPORT VIEWS
CREATE VIEW vHoaDonDaThu AS SELECT h.id AS hoaDonId,b.id AS datBanId,b.khachId,h.ngayThu,h.tongTien FROM tblHoaDon h JOIN tblDatBan b ON b.id=h.datBanId WHERE h.trangThai='DA_THANH_TOAN';
