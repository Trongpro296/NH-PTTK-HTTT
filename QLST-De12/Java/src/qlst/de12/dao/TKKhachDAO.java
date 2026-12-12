package qlst.de12.dao;

import java.util.List;
import java.time.LocalDate;
import qlst.de12.model.KhachHang;
import qlst.de12.model.HoaDon;
import qlst.de12.model.ThongKeKhach;

public abstract class TKKhachDAO {

    /** Cộng tongTien của hóa đơn bán đã hoàn tất theo khách/ngayBan; không nối dòng làm nhân tổng. */
    public abstract List<ThongKeKhach> tongHop(LocalDate tu, LocalDate den);

    /** Lấy hóa đơn của đúng khách, cùng kỳ đã tổng hợp. */
    public abstract List<HoaDon> lanMua(KhachHang kh, LocalDate tu, LocalDate den);
}
