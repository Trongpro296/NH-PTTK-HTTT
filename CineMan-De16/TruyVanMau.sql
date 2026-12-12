-- Mau rut gon; ung dung truyen tham so. HoaDon chi ghi sau khi thu tien thanh cong.
SET @tu='2026-01-01',@den='2026-01-31',@id=1;
SELECT p.id,p.ten AS nhan,SUM(v.giaVe) AS doanhThu FROM vDoanhThuVe v JOIN tblPhim p ON p.id=v.phimId WHERE v.ngayLap>=@tu AND v.ngayLap<DATE_ADD(@den,INTERVAL 1 DAY) GROUP BY p.id,p.ten;
SELECT s.id,CAST(s.gioChieu AS CHAR) AS nhan,SUM(v.giaVe) AS doanhThu FROM vDoanhThuVe v JOIN tblSuatChieu s ON s.id=v.suatId WHERE v.phimId=@id AND v.ngayLap>=@tu AND v.ngayLap<DATE_ADD(@den,INTERVAL 1 DAY) GROUP BY s.id,s.gioChieu;
SELECT v.hoaDonId AS id,CONCAT('HD ',v.hoaDonId) AS nhan,SUM(v.giaVe) AS doanhThu FROM vDoanhThuVe v WHERE v.suatId=@id AND v.ngayLap>=@tu AND v.ngayLap<DATE_ADD(@den,INTERVAL 1 DAY) GROUP BY v.hoaDonId;

-- Ma the hop le duoc doi chieu voi ho so: gan HoaDon.khachId.
-- Khach vang lai: khachId=NULL; khong loai hoa don nay khoi thong ke phim.
SELECT h.id,h.khachId,k.hoTen FROM tblHoaDon h LEFT JOIN tblKhachHang k ON k.id=h.khachId WHERE h.id=@id;
