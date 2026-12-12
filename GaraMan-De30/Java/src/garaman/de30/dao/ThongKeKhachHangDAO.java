package garaman.de30.dao;

import java.util.List;
import java.time.LocalDate;
import garaman.de30.model.KhachHang;
import garaman.de30.model.HoaDon;
import garaman.de30.model.DongHoaDon;
import garaman.de30.model.ThongKeKhachHang;

public abstract class ThongKeKhachHangDAO {

    /** Cộng tongTien của hóa đơn đã thu theo khách và ngày thanh toán; tránh nhân tổng khi nối dòng. */
    public abstract List<ThongKeKhachHang> tongHop(LocalDate tu, LocalDate den);

    /** Lấy đúng đối tượng, cùng kỳ và điều kiện đã dùng khi tổng hợp. */
    public abstract List<HoaDon> lanSua(KhachHang kh, LocalDate tu, LocalDate den);

    /** Đọc các dòng của hóa đơn được chọn, kèm thông tin đầu hóa đơn. */
    public abstract List<DongHoaDon> chiTietHoaDon(long id);
}
