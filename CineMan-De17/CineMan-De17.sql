-- CineMan-De17 | MySQL 8.0.16+ | Chạy trong một schema trống.
CREATE TABLE tblKhachHang (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    hoTen VARCHAR(120) NOT NULL,
    dienThoai VARCHAR(120) NOT NULL,
    UNIQUE (dienThoai)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE tblHoaDon (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    khachId BIGINT NULL,
    ngayLap DATETIME NOT NULL,
    maThe VARCHAR(120) NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE tblVe (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    hoaDonId BIGINT NOT NULL,
    suatId BIGINT NOT NULL,
    ghe VARCHAR(120) NOT NULL,
    giaVe BIGINT NOT NULL,
    UNIQUE (suatId, ghe),
    CHECK (giaVe >= 0)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE tblSuatChieu (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    phimId BIGINT NOT NULL,
    gioChieu DATETIME NOT NULL,
    phong VARCHAR(120) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE tblPhim (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    ten VARCHAR(120) NOT NULL,
    thoiLuong INT NOT NULL,
    CHECK (thoiLuong > 0)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

ALTER TABLE tblHoaDon ADD FOREIGN KEY (khachId) REFERENCES tblKhachHang(id);
ALTER TABLE tblVe ADD FOREIGN KEY (hoaDonId) REFERENCES tblHoaDon(id) ON DELETE CASCADE;
ALTER TABLE tblVe ADD FOREIGN KEY (suatId) REFERENCES tblSuatChieu(id);
ALTER TABLE tblSuatChieu ADD FOREIGN KEY (phimId) REFERENCES tblPhim(id);

-- BEGIN REPORT VIEWS
CREATE VIEW vDoanhThuVe AS SELECT v.id AS veId,v.hoaDonId,v.suatId,s.phimId,h.ngayLap,h.khachId,v.giaVe FROM tblVe v JOIN tblHoaDon h ON h.id=v.hoaDonId JOIN tblSuatChieu s ON s.id=v.suatId;
