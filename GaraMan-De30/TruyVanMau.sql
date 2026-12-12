-- Truy vấn minh họa; ứng dụng truyền tham số, kiểm tra quyền và ánh xạ model/DTO.
SET @tu='2026-01-01', @den='2026-01-31', @id=1;
SELECT khachId,SUM(tongTien) AS doanhThu FROM vHoaDonDaThu WHERE ngayThanhToan>=@tu AND ngayThanhToan<DATE_ADD(@den,INTERVAL 1 DAY) GROUP BY khachId ORDER BY doanhThu DESC;
SELECT * FROM vHoaDonDaThu WHERE khachId=@id AND ngayThanhToan>=@tu AND ngayThanhToan<DATE_ADD(@den,INTERVAL 1 DAY);
SELECT * FROM tblDongHoaDon WHERE hoaDonId=@id;
