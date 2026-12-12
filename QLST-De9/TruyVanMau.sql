-- Truy van mau; ung dung truyen tham so, kiem tra quyen.
SET @tu='2026-01-01',@den='2026-01-31',@id=1,@kh=1;
SELECT * FROM tblDonHang WHERE trangThai='CHUA_XUAT';
SELECT * FROM tblNhanVien WHERE vaiTro='GIAO_HANG';
-- UPDATE tblDonHang SET trangThai='DA_XUAT',nguoiGiaoId=? WHERE id=? AND trangThai='CHUA_XUAT';
-- Chi in/ban giao neu cap nhat dung 1 dong.
SELECT * FROM tblDongDon WHERE donId=@id;
