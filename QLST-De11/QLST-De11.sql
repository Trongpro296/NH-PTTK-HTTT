-- QLST-De11 | MySQL 8.0.16+ | Chạy trong một schema trống.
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
    hangId BIGINT NOT NULL,
    soLuong INT NOT NULL,
    donGiaNhap BIGINT NOT NULL,
    UNIQUE (phieuId, hangId),
    CHECK (soLuong > 0),
    CHECK (donGiaNhap >= 0)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE tblMatHang (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    ten VARCHAR(120) NOT NULL,
    donGia BIGINT NOT NULL,
    CHECK (donGia >= 0)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

ALTER TABLE tblPhieuNhap ADD FOREIGN KEY (nhaCungCapId) REFERENCES tblNhaCungCap(id);
ALTER TABLE tblDongNhap ADD FOREIGN KEY (phieuId) REFERENCES tblPhieuNhap(id) ON DELETE CASCADE;
ALTER TABLE tblDongNhap ADD FOREIGN KEY (hangId) REFERENCES tblMatHang(id);

-- BEGIN REPORT VIEWS
CREATE VIEW vLuongNhap AS SELECT d.id AS dongId,p.id AS phieuId,p.nhaCungCapId,p.ngayNhap,d.hangId,d.soLuong FROM tblDongNhap d JOIN tblPhieuNhap p ON p.id=d.phieuId;
