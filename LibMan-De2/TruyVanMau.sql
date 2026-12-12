-- Truy vấn minh họa; ứng dụng truyền tham số và ánh xạ kết quả vào model/DTO.
SET @tu='2026-01-01', @den='2026-01-31', @id=1;
SELECT d.* FROM tblDongMuon d JOIN tblPhieuMuon p ON p.id=d.phieuId WHERE p.docGiaId=@id AND NOT EXISTS (SELECT 1 FROM tblDongTra t WHERE t.dongMuonId=d.id);
SELECT COALESCE(SUM(tienPhat),0) AS tongPhat FROM tblDongTra WHERE phieuId=@id;
