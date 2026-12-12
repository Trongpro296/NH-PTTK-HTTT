-- Truy van mau: ung dung truyen tham so; khach lay tu phien dang nhap.
SET @tu='2026-01-01', @den='2026-01-31', @id=1, @kh=1;
SELECT * FROM tblKhachHang WHERE dienThoai='0900';
SELECT * FROM tblNhaCungCap WHERE ten LIKE '%A%';
SELECT * FROM tblMatHang WHERE ten LIKE '%Hang%';
SELECT SUM(soLuong*donGiaNhap) AS tongTien FROM tblDongNhap WHERE phieuId=@id;

-- dangKy(): luu khach va cap the dien tu trong cung giao dich.
-- @id la id khach vua INSERT thanh cong (LAST_INSERT_ID()).
START TRANSACTION;
INSERT INTO tblKhachHang(hoTen,dienThoai,diaChi) VALUES('Khach mau','0900000001','Dia chi mau');
SET @khachMoi=LAST_INSERT_ID();
INSERT INTO tblTheThanhVien(khachId,ngayCap) VALUES(@khachMoi,CURRENT_DATE());
COMMIT;
SELECT k.id AS maHoSo,t.id AS maThe,t.ngayCap FROM tblKhachHang k JOIN tblTheThanhVien t ON t.khachId=k.id WHERE k.id=@khachMoi;
