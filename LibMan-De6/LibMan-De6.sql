-- LibMan-De6 | MySQL 8.0.16+ | Chạy trong một schema trống.
CREATE TABLE tblDocGia (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    hoTen VARCHAR(120) NOT NULL,
    dienThoai VARCHAR(120) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE tblTheDocGia (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    maThe VARCHAR(120) NOT NULL,
    docGiaId BIGINT NOT NULL,
    ngayCap DATE NOT NULL,
    UNIQUE (maThe),
    UNIQUE (docGiaId)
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
    taiLieuId BIGINT NOT NULL,
    soLuong INT NOT NULL,
    donGia BIGINT NOT NULL,
    UNIQUE (phieuId, taiLieuId),
    CHECK (soLuong > 0),
    CHECK (donGia >= 0)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE tblTaiLieu (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    maTaiLieu VARCHAR(120) NOT NULL,
    ten VARCHAR(120) NOT NULL,
    theLoai VARCHAR(120) NOT NULL,
    UNIQUE (maTaiLieu)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

ALTER TABLE tblTheDocGia ADD FOREIGN KEY (docGiaId) REFERENCES tblDocGia(id);
ALTER TABLE tblPhieuNhap ADD FOREIGN KEY (nhaCungCapId) REFERENCES tblNhaCungCap(id);
ALTER TABLE tblDongNhap ADD FOREIGN KEY (phieuId) REFERENCES tblPhieuNhap(id) ON DELETE CASCADE;
ALTER TABLE tblDongNhap ADD FOREIGN KEY (taiLieuId) REFERENCES tblTaiLieu(id);

CREATE VIEW vLuongNhap AS SELECT d.id AS dongNhapId, p.id AS phieuId, p.nhaCungCapId, p.ngayNhap, d.taiLieuId, d.soLuong FROM tblDongNhap d JOIN tblPhieuNhap p ON p.id=d.phieuId;
