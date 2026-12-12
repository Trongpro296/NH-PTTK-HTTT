package restman.de23.dao;

import java.util.List;
import java.time.LocalDate;
import restman.de23.model.DongGoi;
import restman.de23.model.DongThongKe;

public abstract class TKMonDAO {

    /** Lọc hóa đơn DA_THANH_TOAN theo ngayThu; SUM(số lượng × giá chốt) theo món. */
    public abstract List<DongThongKe> tongHop(LocalDate tu, LocalDate den);

    /** Cùng món/kỳ; mỗi dòng kết quả là một DongGoi, id mang mã hóa đơn để mở chi tiết. */
    public abstract List<DongThongKe> lanGoi(long monId, LocalDate tu, LocalDate den);

    /** Lấy tất cả dòng thuộc các phiếu của lượt ăn trên hóa đơn, kèm thông tin đầu hóa đơn. */
    public abstract List<DongGoi> chiTietHoaDon(long hdId);
}
