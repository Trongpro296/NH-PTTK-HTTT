package qlst.de11.dao;

import java.util.List;
import java.time.LocalDate;
import qlst.de11.model.NhaCungCap;
import qlst.de11.model.PhieuNhap;
import qlst.de11.model.DongNhap;
import qlst.de11.model.ThongKeNCC;

public abstract class TKNCCDAO {

    /** Lọc ngày nhập; SUM(soLuong) dòng nhập theo NCC, không cộng tiền hoặc đếm hóa đơn. */
    public abstract List<ThongKeNCC> tongHop(LocalDate tu, LocalDate den);

    /** Lấy đúng NCC và cùng kỳ đã dùng khi tổng hợp. */
    public abstract List<PhieuNhap> lanNhap(NhaCungCap ncc, LocalDate tu, LocalDate den);

    /** Đọc đầu phiếu và các dòng của lần nhập được chọn. */
    public abstract List<DongNhap> chiTietHoaDon(long id);
}
