-- Truy van mau: ung dung truyen tham so; khach lay tu phien dang nhap.
SET @tu='2026-01-01', @den='2026-01-31', @id=1, @kh=1;
SELECT hangId,SUM(thanhTien) AS doanhThu FROM vDongDaXuat WHERE ngayXuat>=@tu AND ngayXuat<DATE_ADD(@den,INTERVAL 1 DAY) GROUP BY hangId ORDER BY doanhThu DESC;
SELECT * FROM vDongDaXuat WHERE hangId=@id AND ngayXuat>=@tu AND ngayXuat<DATE_ADD(@den,INTERVAL 1 DAY) ORDER BY ngayXuat,donId;
