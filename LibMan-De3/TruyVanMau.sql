-- Truy vấn minh họa; ứng dụng truyền tham số và ánh xạ kết quả vào model/DTO.
SET @tu='2026-01-01', @den='2026-01-31', @id=1;
SELECT SUM(soLuong*donGia) AS tongTien FROM tblDongNhap WHERE phieuId=@id;
SELECT d.*,t.ten FROM tblDongNhap d JOIN tblTaiLieu t ON t.id=d.taiLieuId WHERE d.phieuId=@id;
