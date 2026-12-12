package restman.de24.dao;

import java.util.List;
import java.time.LocalDate;
import restman.de24.model.HoaDon;
import restman.de24.model.DongGoi;
import restman.de24.model.DongThongKe;

public abstract class TKKhachDAO {

    /** Cộng tongTien đầu hóa đơn đã thu theo khách/ngayThu; không nhân tổng khi nối dòng. */
    public abstract List<DongThongKe> tongHop(LocalDate tu, LocalDate den);

    /** Lấy hóa đơn đã thu của đúng khách, cùng kỳ tổng hợp. */
    public abstract List<HoaDon> cacLan(long khachId, LocalDate tu, LocalDate den);

    /** Lấy mọi dòng món của lượt ăn trên hóa đơn được chọn. */
    public abstract List<DongGoi> chiTietHoaDon(long hdId);
}
