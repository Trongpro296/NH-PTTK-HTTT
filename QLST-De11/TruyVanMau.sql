-- Truy van mau; ung dung truyen tham so, kiem tra quyen.
SET @tu='2026-01-01',@den='2026-01-31',@id=1,@kh=1;
SELECT nhaCungCapId,SUM(soLuong) AS soLuong FROM vLuongNhap WHERE ngayNhap>=@tu AND ngayNhap<DATE_ADD(@den,INTERVAL 1 DAY) GROUP BY nhaCungCapId ORDER BY soLuong DESC;
SELECT * FROM tblPhieuNhap WHERE nhaCungCapId=@id AND ngayNhap>=@tu AND ngayNhap<DATE_ADD(@den,INTERVAL 1 DAY) ORDER BY ngayNhap,id;
SELECT d.*,p.tongTien,p.ngayNhap FROM tblDongNhap d JOIN tblPhieuNhap p ON p.id=d.phieuId WHERE p.id=@id;
