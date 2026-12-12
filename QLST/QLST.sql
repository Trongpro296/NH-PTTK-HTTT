-- QLST-De10 | MySQL 8.0.16+ | Chạy trong một schema trống.
CREATE TABLE tblKhachHang (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    hoTen VARCHAR(120) NOT NULL,
    dienThoai VARCHAR(120) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE tblHoaDon (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    khachId BIGINT NULL,
    ngayBan DATETIME NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE tblDongBan (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    hoaDonId BIGINT NOT NULL,
    matHangId BIGINT NOT NULL,
    soLuong INT NOT NULL,
    donGiaBan BIGINT NOT NULL,
    UNIQUE (hoaDonId, matHangId),
    CHECK (soLuong > 0),
    CHECK (donGiaBan >= 0)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE tblMatHang (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    ten VARCHAR(120) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

ALTER TABLE tblHoaDon ADD FOREIGN KEY (khachId) REFERENCES tblKhachHang(id);
ALTER TABLE tblDongBan ADD FOREIGN KEY (hoaDonId) REFERENCES tblHoaDon(id) ON DELETE CASCADE;
ALTER TABLE tblDongBan ADD FOREIGN KEY (matHangId) REFERENCES tblMatHang(id);

-- Kết quả tổng hợp của DAO; khoảng ngày bao gồm hai ngày biên.
-- Hai tham số ngày do lớp gọi truyền vào.
CREATE VIEW vDongDoanhThu AS
SELECT d.matHangId, h.ngayBan, d.soLuong * d.donGiaBan AS thanhTien
FROM tblDongBan d JOIN tblHoaDon h ON h.id = d.hoaDonId;
-- SELECT matHangId, SUM(thanhTien) AS doanhThu FROM vDongDoanhThu
-- WHERE ngayBan >= ? AND ngayBan < DATE_ADD(?, INTERVAL 1 DAY) GROUP BY matHangId;
