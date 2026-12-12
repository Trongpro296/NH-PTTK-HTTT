-- GaraMan-De31 | MySQL 8.0.16+ | Chạy trong một schema trống.
CREATE TABLE tblKhachHang (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    hoTen VARCHAR(120) NOT NULL,
    dienThoai VARCHAR(120) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE tblLichHen (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    khachId BIGINT NOT NULL,
    gioHen DATETIME NOT NULL,
    tenLienHe VARCHAR(120) NOT NULL,
    sdtLienHe VARCHAR(120) NOT NULL,
    UNIQUE (khachId, gioHen)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE tblNhaCungCap (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    ten VARCHAR(120) NOT NULL,
    dienThoai VARCHAR(120) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE tblPhieuNhap (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nhaCungCapId BIGINT NOT NULL,
    ngayNhap DATETIME NOT NULL,
    tongTien BIGINT NOT NULL,
    CHECK (tongTien >= 0)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE tblDongNhap (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    phieuId BIGINT NOT NULL,
    hangMucId BIGINT NOT NULL,
    soLuong INT NOT NULL,
    donGiaNhap BIGINT NOT NULL,
    UNIQUE (phieuId, hangMucId),
    CHECK (soLuong > 0),
    CHECK (donGiaNhap >= 0)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE tblHangMuc (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    ten VARCHAR(120) NOT NULL,
    loai VARCHAR(120) NOT NULL,
    donGia BIGINT NOT NULL,
    CHECK (loai IN ('DICH_VU','PHU_TUNG')),
    CHECK (donGia >= 0)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

ALTER TABLE tblLichHen ADD FOREIGN KEY (khachId) REFERENCES tblKhachHang(id);
ALTER TABLE tblPhieuNhap ADD FOREIGN KEY (nhaCungCapId) REFERENCES tblNhaCungCap(id);
ALTER TABLE tblDongNhap ADD FOREIGN KEY (phieuId) REFERENCES tblPhieuNhap(id) ON DELETE CASCADE;
ALTER TABLE tblDongNhap ADD FOREIGN KEY (hangMucId) REFERENCES tblHangMuc(id);

CREATE VIEW vLuongNhap AS SELECT d.id AS dongId,p.id AS phieuId,p.nhaCungCapId,p.ngayNhap,d.soLuong FROM tblDongNhap d JOIN tblPhieuNhap p ON p.id=d.phieuId JOIN tblHangMuc m ON m.id=d.hangMucId WHERE m.loai='PHU_TUNG';
