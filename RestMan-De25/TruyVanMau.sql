-- Mau rut gon; ung dung truyen tham so, kiem tra quyen.
SET @tu='2026-01-01',@den='2026-01-31',@id=1,@dv='kg';
SELECT m.*,l.ten AS tenLoai FROM tblMonAn m JOIN tblLoaiMon l ON l.id=m.loaiId WHERE m.ten LIKE '%Mon%';
SELECT n.id AS nccId,n.ten AS nhan,SUM(v.soLuong) AS soLuong FROM vLuongNhap v JOIN tblNhaCungCap n ON n.id=v.nhaCungCapId WHERE v.donVi=@dv AND ngayNhap>=@tu AND ngayNhap<DATE_ADD(@den,INTERVAL 1 DAY) GROUP BY n.id,n.ten;
SELECT p.* FROM tblPhieuNhap p WHERE p.nhaCungCapId=@id AND p.ngayNhap>=@tu AND p.ngayNhap<DATE_ADD(@den,INTERVAL 1 DAY) AND EXISTS (SELECT 1 FROM tblDongNhap d JOIN tblNguyenLieu n ON n.id=d.nguyenLieuId WHERE d.phieuId=p.id AND n.donVi=@dv);
SELECT d.*,n.donVi FROM tblDongNhap d JOIN tblNguyenLieu n ON n.id=d.nguyenLieuId WHERE d.phieuId=@id;
