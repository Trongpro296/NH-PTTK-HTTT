-- Mau rut gon; ung dung truyen tham so, kiem tra quyen.
SET @tu='2026-01-01',@den='2026-01-31',@id=1,@dv='kg';
SELECT * FROM tblMonAn WHERE ten LIKE '%Mon%';
SELECT k.id,k.hoTen AS nhan,SUM(v.tongTien) AS doanhThu FROM vHoaDonDaThu v JOIN tblKhachHang k ON k.id=v.khachId WHERE v.ngayThu>=@tu AND v.ngayThu<DATE_ADD(@den,INTERVAL 1 DAY) GROUP BY k.id,k.hoTen;
SELECT * FROM vHoaDonDaThu v WHERE v.khachId=@id AND v.ngayThu>=@tu AND v.ngayThu<DATE_ADD(@den,INTERVAL 1 DAY);
SELECT d.*,h.ngayThu,h.tongTien FROM tblHoaDon h JOIN tblPhieuGoi g ON g.datBanId=h.datBanId JOIN tblDongGoi d ON d.phieuId=g.id WHERE h.id=@id;
