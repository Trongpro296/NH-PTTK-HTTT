-- Mau rut gon; ung dung truyen tham so, kiem tra quyen.
SET @tu='2026-01-01',@den='2026-01-31',@id=1,@dv='kg';
SELECT m.*,l.ten AS tenLoai FROM tblMonAn m JOIN tblLoaiMon l ON l.id=m.loaiId WHERE m.ten LIKE '%Mon%';
SELECT * FROM tblNhaCungCap WHERE ten LIKE '%A%';
SELECT * FROM tblNguyenLieu WHERE ten LIKE '%Gao%';
SELECT CAST(ROUND(SUM(soLuong*donGiaNhap),0) AS SIGNED) AS tongTien FROM tblDongNhap WHERE phieuId=@id;
