package shopman.de36.dao;

import java.util.List;
import java.time.LocalDate;
import shopman.de36.model.KhachHang;
import shopman.de36.model.DonHang;
import shopman.de36.model.DongDon;
import shopman.de36.model.ThongKeKhach;

public abstract class TKKhachDAO {

    /** Lọc đơn DA_XUAT theo ngày xuất; cộng tongTien theo khách trước khi nối dòng để tránh nhân tổng. */
    public abstract List<ThongKeKhach> tongHop(LocalDate tu, LocalDate den);

    /** Lấy đúng đối tượng, cùng kỳ và điều kiện với tổng hợp. */
    public abstract List<DonHang> lanMua(KhachHang kh, LocalDate tu, LocalDate den);

    /** Lấy các dòng và đầu hóa đơn của lần được chọn. */
    public abstract List<DongDon> chiTietHoaDon(long id);
}
