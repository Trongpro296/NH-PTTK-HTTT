-- Truy vấn minh họa; ứng dụng truyền tham số, kiểm tra quyền và ánh xạ model/DTO.
SET @tu='2026-01-01', @den='2026-01-31', @id=1;
SELECT p.* FROM tblPhieuNhan p LEFT JOIN tblHoaDon h ON h.phieuId=p.id WHERE p.khachId=@id AND (h.id IS NULL OR h.trangThai<>'DA_THANH_TOAN');
SELECT * FROM tblDongPhieu WHERE phieuId=@id;
SELECT d.*,m.ten FROM tblDongHoaDon d JOIN tblHangMuc m ON m.id=d.hangMucId WHERE d.hoaDonId=@id;
-- Chỉ thực hiện sau khi đã nhận tiền, trong giao dịch:
-- UPDATE tblHoaDon SET trangThai='DA_THANH_TOAN',ngayThanhToan=NOW() WHERE id=? AND trangThai='XAC_NHAN';
-- Phải kiểm tra đúng 1 dòng được cập nhật.
