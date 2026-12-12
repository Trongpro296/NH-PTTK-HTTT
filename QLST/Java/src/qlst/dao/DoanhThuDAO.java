package qlst.dao;

import java.util.List;
import java.time.LocalDate;
import qlst.model.DongBan;
import qlst.model.MatHang;
import qlst.model.DongThongKe;

public abstract class DoanhThuDAO {

    /** Nhóm theo mặt hàng và cộng số lượng × đơn giá bán trong kỳ. */
    public abstract List<DongThongKe> tongHop(LocalDate tu, LocalDate den);

    /** Đọc các dòng giao dịch của mặt hàng trong cùng khoảng ngày. */
    public abstract List<DongBan> giaoDich(MatHang hang, LocalDate tu, LocalDate den);
}
