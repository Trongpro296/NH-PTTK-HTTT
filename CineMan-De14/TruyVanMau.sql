-- Mau rut gon; ung dung truyen tham so. HoaDon chi ghi sau khi thu tien thanh cong.
SET @tu='2026-01-01',@den='2026-01-31',@id=1;
SELECT * FROM tblPhim WHERE ten LIKE '%Phim%';
SELECT * FROM tblSuatChieu WHERE phimId=@id AND gioChieu>=NOW();
SELECT ghe FROM tblVe WHERE suatId=@id;
-- gheTrong = so do ghe cau hinh TRU ghe da ban.
-- Sau thu tien: tao HoaDon + Ve cung giao dich; UNIQUE(suatId,ghe) chan ban trung.

-- Ma the hop le duoc doi chieu voi ho so: gan HoaDon.khachId.
-- Khach vang lai: khachId=NULL; khong loai hoa don nay khoi thong ke phim.
SELECT h.id,h.khachId,k.hoTen FROM tblHoaDon h LEFT JOIN tblKhachHang k ON k.id=h.khachId WHERE h.id=@id;
