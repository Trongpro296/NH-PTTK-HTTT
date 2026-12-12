-- Truy vấn minh họa; ứng dụng truyền tham số, kiểm tra quyền và ánh xạ model/DTO.
SET @tu='2026-01-01', @den='2026-01-31', @id=1;
SELECT nhaCungCapId,SUM(soLuong) AS soLuong FROM vLuongNhap WHERE ngayNhap>=@tu AND ngayNhap<DATE_ADD(@den,INTERVAL 1 DAY) GROUP BY nhaCungCapId ORDER BY soLuong DESC;
SELECT * FROM tblPhieuNhap WHERE nhaCungCapId=@id AND ngayNhap>=@tu AND ngayNhap<DATE_ADD(@den,INTERVAL 1 DAY);
SELECT * FROM tblDongNhap WHERE phieuId=@id;
