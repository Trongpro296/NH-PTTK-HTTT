-- Truy vấn minh họa; ứng dụng truyền tham số và ánh xạ kết quả vào model/DTO.
SET @tu='2026-01-01', @den='2026-01-31', @id=1;
SELECT docGiaId,COUNT(*) AS soLuot FROM tblPhieuMuon WHERE ngayMuon >= @tu AND ngayMuon < DATE_ADD(@den,INTERVAL 1 DAY) GROUP BY docGiaId ORDER BY soLuot DESC;
SELECT * FROM tblPhieuMuon WHERE docGiaId=@id AND ngayMuon >= @tu AND ngayMuon < DATE_ADD(@den,INTERVAL 1 DAY);
SELECT * FROM tblDongMuon WHERE phieuId=@id;
