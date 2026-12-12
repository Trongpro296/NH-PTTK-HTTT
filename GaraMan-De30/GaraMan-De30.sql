-- GaraMan-De30 | MySQL 8.0.16+ | Chạy trong một schema trống.
CREATE TABLE tblKhachHang (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    hoTen VARCHAR(120) NOT NULL,
    dienThoai VARCHAR(120) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE tblXe (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    bienSo VARCHAR(120) NOT NULL,
    UNIQUE (bienSo)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE tblNhanVien (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    hoTen VARCHAR(120) NOT NULL,
    vaiTro VARCHAR(120) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE tblPhieuNhan (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    khachId BIGINT NOT NULL,
    xeId BIGINT NOT NULL,
    nguoiLapId BIGINT NOT NULL,
    ngayNhan DATETIME NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE tblHoaDon (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    phieuId BIGINT NOT NULL,
    ngayLap DATETIME NOT NULL,
    trangThai VARCHAR(120) NOT NULL,
    ngayThanhToan DATETIME NULL,
    tongTien BIGINT NOT NULL,
    UNIQUE (phieuId),
    CHECK (tongTien >= 0),
    CHECK (trangThai IN ('XAC_NHAN','DA_THANH_TOAN')),
    CHECK (trangThai <> 'DA_THANH_TOAN' OR ngayThanhToan IS NOT NULL)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE tblHangMuc (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    ten VARCHAR(120) NOT NULL,
    loai VARCHAR(120) NOT NULL,
    donGia BIGINT NOT NULL,
    CHECK (loai IN ('DICH_VU','PHU_TUNG')),
    CHECK (donGia >= 0)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE tblDongHoaDon (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    hoaDonId BIGINT NOT NULL,
    hangMucId BIGINT NOT NULL,
    soLuong INT NOT NULL,
    donGiaChot BIGINT NOT NULL,
    UNIQUE (hoaDonId, hangMucId),
    CHECK (soLuong > 0),
    CHECK (donGiaChot >= 0)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

ALTER TABLE tblPhieuNhan ADD FOREIGN KEY (khachId) REFERENCES tblKhachHang(id);
ALTER TABLE tblPhieuNhan ADD FOREIGN KEY (xeId) REFERENCES tblXe(id);
ALTER TABLE tblPhieuNhan ADD FOREIGN KEY (nguoiLapId) REFERENCES tblNhanVien(id);
ALTER TABLE tblHoaDon ADD FOREIGN KEY (phieuId) REFERENCES tblPhieuNhan(id);
ALTER TABLE tblDongHoaDon ADD FOREIGN KEY (hoaDonId) REFERENCES tblHoaDon(id) ON DELETE CASCADE;
ALTER TABLE tblDongHoaDon ADD FOREIGN KEY (hangMucId) REFERENCES tblHangMuc(id);

CREATE VIEW vHoaDonDaThu AS SELECT h.id AS hoaDonId,h.phieuId,p.khachId,h.ngayThanhToan,h.tongTien FROM tblHoaDon h JOIN tblPhieuNhan p ON p.id=h.phieuId WHERE h.trangThai='DA_THANH_TOAN';
