-- Truy van mau; ung dung truyen tham so, kiem tra quyen.
SET @tu='2026-01-01',@den='2026-01-31',@id=1,@kh=1;
SELECT khachId,SUM(tongTien) AS doanhThu FROM vHoaDonBan WHERE ngayBan>=@tu AND ngayBan<DATE_ADD(@den,INTERVAL 1 DAY) GROUP BY khachId ORDER BY doanhThu DESC;
SELECT * FROM vHoaDonBan WHERE khachId=@id AND ngayBan>=@tu AND ngayBan<DATE_ADD(@den,INTERVAL 1 DAY) ORDER BY ngayBan,hoaDonId;
