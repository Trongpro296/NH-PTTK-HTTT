-- RestMan-De25 | MySQL 8.0.16+ | Chạy trong một schema trống.
CREATE TABLE tblMonAn (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    ten VARCHAR(120) NOT NULL,
    loaiId BIGINT NOT NULL,
    donGia BIGINT NOT NULL,
    CHECK (donGia >= 0)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE tblNhaCungCap (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    ten VARCHAR(120) NOT NULL,
    dienThoai VARCHAR(120) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE tblNguyenLieu (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    ten VARCHAR(120) NOT NULL,
    donVi VARCHAR(120) NOT NULL,
    donGiaNhap BIGINT NOT NULL,
    CHECK (donGiaNhap >= 0)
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
    nguyenLieuId BIGINT NOT NULL,
    soLuong DECIMAL(12,3) NOT NULL,
    donGiaNhap BIGINT NOT NULL,
    UNIQUE (phieuId, nguyenLieuId),
    CHECK (soLuong > 0),
    CHECK (donGiaNhap >= 0)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE tblLoaiMon (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    ten VARCHAR(120) NOT NULL,
    UNIQUE (ten)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

ALTER TABLE tblMonAn ADD FOREIGN KEY (loaiId) REFERENCES tblLoaiMon(id);
ALTER TABLE tblPhieuNhap ADD FOREIGN KEY (nhaCungCapId) REFERENCES tblNhaCungCap(id);
ALTER TABLE tblDongNhap ADD FOREIGN KEY (phieuId) REFERENCES tblPhieuNhap(id) ON DELETE CASCADE;
ALTER TABLE tblDongNhap ADD FOREIGN KEY (nguyenLieuId) REFERENCES tblNguyenLieu(id);

-- BEGIN REPORT VIEWS
CREATE VIEW vLuongNhap AS SELECT d.id AS dongId,p.id AS phieuId,p.nhaCungCapId,p.ngayNhap,n.donVi,d.soLuong FROM tblDongNhap d JOIN tblPhieuNhap p ON p.id=d.phieuId JOIN tblNguyenLieu n ON n.id=d.nguyenLieuId;
