-- Truy van mau: ung dung truyen tham so; khach lay tu phien dang nhap.
SET @tu='2026-01-01', @den='2026-01-31', @id=1, @kh=1;
SELECT khachId,SUM(tongTien) AS doanhThu FROM vDonDaXuat WHERE ngayXuat>=@tu AND ngayXuat<DATE_ADD(@den,INTERVAL 1 DAY) GROUP BY khachId ORDER BY doanhThu DESC;
SELECT * FROM vDonDaXuat WHERE khachId=@id AND ngayXuat>=@tu AND ngayXuat<DATE_ADD(@den,INTERVAL 1 DAY) ORDER BY ngayXuat,donId;
SELECT d.*,h.ngayXuat,h.tongTien FROM tblDongDon d JOIN tblDonHang h ON h.id=d.donId WHERE h.id=@id;
