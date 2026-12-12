-- Truy van mau: ung dung truyen tham so; khach lay tu phien dang nhap.
SET @tu='2026-01-01', @den='2026-01-31', @id=1, @kh=1;
SELECT * FROM tblMatHang WHERE ten LIKE '%Hang%';
SELECT SUM(soLuong*donGiaBan) AS tongTien FROM tblDongDon WHERE donId=@id;
-- Submit: kiem tra gio khong rong, gop trung hang, lay gia tu danh muc;
-- INSERT DonHang va DongDon trong cung giao dich, CHUA_XUAT, ngayXuat=NULL.
