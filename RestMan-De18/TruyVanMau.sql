-- Mau rut gon; ung dung truyen tham so, kiem tra quyen.
SET @tu='2026-01-01',@den='2026-01-31',@id=1,@dv='kg';
SELECT m.*,l.ten AS tenLoai FROM tblMonAn m JOIN tblLoaiMon l ON l.id=m.loaiId WHERE m.ten LIKE '%Mon%';
SET @gio='2027-01-01 19:00',@ketThuc=DATE_ADD(@gio,INTERVAL 2 HOUR);
SELECT b.* FROM tblBan b WHERE NOT EXISTS (SELECT 1 FROM tblDatBan d WHERE d.banId=b.id AND d.gioHen<@ketThuc AND d.ketThuc>@gio);
-- Luu dat: khoa dong tblBan bang SELECT ... FOR UPDATE; kiem tra lai giao nhau, roi INSERT trong cung giao dich.

-- Danh muc loai co san, hien trong cbbLoaiMon cua UC Them mon.
SELECT * FROM tblLoaiMon ORDER BY ten;
