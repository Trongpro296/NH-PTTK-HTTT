-- Mau rut gon; ung dung truyen tham so. HoaDon chi ghi sau khi thu tien thanh cong.
SET @tu='2026-01-01',@den='2026-01-31',@id=1;
SELECT k.id,k.hoTen AS nhan,SUM(v.giaVe) AS doanhThu FROM vDoanhThuVe v JOIN tblKhachHang k ON k.id=v.khachId WHERE v.ngayLap>=@tu AND v.ngayLap<DATE_ADD(@den,INTERVAL 1 DAY) GROUP BY k.id,k.hoTen;
SELECT v.hoaDonId AS id,CONCAT('HD ',v.hoaDonId) AS nhan,SUM(v.giaVe) AS doanhThu FROM vDoanhThuVe v WHERE v.khachId=@id AND v.ngayLap>=@tu AND v.ngayLap<DATE_ADD(@den,INTERVAL 1 DAY) GROUP BY v.hoaDonId;
