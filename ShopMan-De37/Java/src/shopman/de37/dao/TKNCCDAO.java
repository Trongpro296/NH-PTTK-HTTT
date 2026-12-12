package shopman.de37.dao;

import java.util.List;
import java.time.LocalDate;
import shopman.de37.model.NhaCungCap;
import shopman.de37.model.PhieuNhap;
import shopman.de37.model.DongNhap;
import shopman.de37.model.ThongKeNCC;

public abstract class TKNCCDAO {

    /** Lọc ngày nhập; SUM(soLuong) các dòng theo NCC, không cộng số tiền hoặc số hóa đơn. */
    public abstract List<ThongKeNCC> tongHop(LocalDate tu, LocalDate den);

    /** Lấy đúng đối tượng, cùng kỳ và điều kiện với tổng hợp. */
    public abstract List<PhieuNhap> lanNhap(NhaCungCap ncc, LocalDate tu, LocalDate den);

    /** Lấy các dòng và đầu hóa đơn của lần được chọn. */
    public abstract List<DongNhap> chiTietHoaDon(long id);
}
