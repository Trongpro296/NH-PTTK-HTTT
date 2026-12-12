package cineman.de17.dao;

import java.util.List;
import java.time.LocalDate;
import cineman.de17.model.DongThongKe;

public abstract class TKKhachDAO {

    /** Lọc ngày lập hóa đơn; cộng giá thực thu của từng vé theo khachId, bỏ hóa đơn khachId NULL. */
    public abstract List<DongThongKe> tongHop(LocalDate tu, LocalDate den);

    /** Cùng khách/kỳ; nhóm vé theo hóa đơn để hiện từng giao dịch và số tiền. */
    public abstract List<DongThongKe> giaoDich(long khachId, LocalDate tu, LocalDate den);
}
