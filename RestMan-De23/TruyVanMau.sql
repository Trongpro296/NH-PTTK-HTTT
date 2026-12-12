-- Mau rut gon; ung dung truyen tham so, kiem tra quyen.
SET @tu='2026-01-01',@den='2026-01-31',@id=1,@dv='kg';
SELECT * FROM tblMonAn WHERE ten LIKE '%Mon%';
SELECT m.id,m.ten AS nhan,SUM(v.thanhTien) AS doanhThu FROM vMonDaThu v JOIN tblMonAn m ON m.id=v.monId WHERE v.ngayThu>=@tu AND v.ngayThu<DATE_ADD(@den,INTERVAL 1 DAY) GROUP BY m.id,m.ten;
SELECT v.hoaDonId AS id,CONCAT('Phieu ',v.phieuId,' dong ',v.dongId) AS nhan,v.thanhTien AS doanhThu FROM vMonDaThu v WHERE v.monId=@id AND v.ngayThu>=@tu AND v.ngayThu<DATE_ADD(@den,INTERVAL 1 DAY);
SELECT d.*,h.ngayThu,h.tongTien FROM tblHoaDon h JOIN tblPhieuGoi g ON g.datBanId=h.datBanId JOIN tblDongGoi d ON d.phieuId=g.id WHERE h.id=@id;
