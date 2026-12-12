-- Truy van mau; ung dung truyen tham so, kiem tra quyen.
SET @tu='2026-01-01',@den='2026-01-31',@id=1,@kh=1;
SELECT * FROM tblMatHang WHERE ten LIKE '%Hang%';
SELECT * FROM tblMatHang WHERE id=@id;
-- UPDATE tblMatHang SET ten=?,donGia=? WHERE id=?; kiem tra 1 dong cap nhat.
SELECT SUM(soLuong*donGiaBan) AS tongTien FROM tblDongDon WHERE donId=@id;
-- Submit gio: khach tu phien; kiem tra so luong/gia; luu DonHang va DongDon trong cung giao dich.
