-- Mau rut gon; ung dung truyen tham so. HoaDon chi ghi sau khi thu tien thanh cong.
SET @tu='2026-01-01',@den='2026-01-31',@id=1;
SET @batDau='2027-01-01 10:30:00',@ketThuc='2027-01-01 12:00:00';
SELECT * FROM tblPhim WHERE ten LIKE '%Phim%';
SELECT p.* FROM tblPhongChieu p WHERE NOT EXISTS (SELECT 1 FROM tblSuatChieu s WHERE s.phongId=p.id AND s.gioChieu<@ketThuc AND s.ketThuc>@batDau);
SELECT * FROM tblPhim WHERE dangChieu=1;
-- Luu suat: START TRANSACTION; khoa dong tblPhongChieu bang SELECT ... FOR UPDATE;
-- kiem tra lai giao nhau va thoi luong phim; INSERT neu hop le; COMMIT/ROLLBACK.
