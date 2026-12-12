-- Truy vấn minh họa; ứng dụng truyền tham số, kiểm tra quyền và ánh xạ model/DTO.
SET @tu='2026-01-01', @den='2026-01-31', @id=1;
SELECT * FROM tblHangMuc WHERE loai='PHU_TUNG' AND ten LIKE '%loc%';
SELECT SUM(soLuong*donGiaNhap) AS tongTien FROM tblDongNhap WHERE phieuId=@id;
