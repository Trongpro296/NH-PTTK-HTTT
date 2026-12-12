-- Mau rut gon; ung dung truyen tham so, kiem tra quyen.
SET @tu='2026-01-01',@den='2026-01-31',@id=1,@dv='kg';
SELECT * FROM tblMonAn WHERE ten LIKE '%Mon%';
SELECT * FROM tblDatBan WHERE tenKhach LIKE '%A%';
SELECT d.*,g.thoiDiem,d.soLuong*d.donGiaChot AS thanhTien FROM tblDongGoi d JOIN tblPhieuGoi g ON g.id=d.phieuId WHERE g.datBanId=@id;
SELECT SUM(d.soLuong*d.donGiaChot) AS tongTien FROM tblDongGoi d JOIN tblPhieuGoi g ON g.id=d.phieuId WHERE g.datBanId=@id;
-- Sau nhan tien: UPDATE tblHoaDon SET trangThai='DA_THANH_TOAN',ngayThu=NOW() WHERE id=? AND trangThai='XAC_NHAN'; kiem tra 1 dong cap nhat.
