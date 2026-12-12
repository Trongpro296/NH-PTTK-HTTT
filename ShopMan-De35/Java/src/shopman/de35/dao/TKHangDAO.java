package shopman.de35.dao;

import java.util.List;
import java.time.LocalDate;
import shopman.de35.model.DongDon;
import shopman.de35.model.MatHang;
import shopman.de35.model.ThongKeHang;

public abstract class TKHangDAO {

    /** Lọc đơn DA_XUAT theo ngày xuất; cộng số lượng × donGiaBan theo mặt hàng, không dùng giá hiện hành. */
    public abstract List<ThongKeHang> tongHop(LocalDate tu, LocalDate den);

    /** Lấy đúng đối tượng, cùng kỳ và điều kiện với tổng hợp. */
    public abstract List<DongDon> lanBan(MatHang hang, LocalDate tu, LocalDate den);
}
