-- Mau rut gon; ung dung truyen tham so, kiem tra quyen.
SET @tu='2026-01-01',@den='2026-01-31',@id=1,@dv='kg';
SELECT * FROM tblMonAn WHERE ten LIKE '%Mon%';
SELECT * FROM tblMonAn WHERE ten LIKE '%Mon%' OR theLoai LIKE '%Chinh%';
SELECT x.*,m.ten FROM tblMonTrongCombo x JOIN tblMonAn m ON m.id=x.monId WHERE x.comboId=@id;
