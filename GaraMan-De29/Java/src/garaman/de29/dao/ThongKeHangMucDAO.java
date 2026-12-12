package garaman.de29.dao;

import java.util.List;
import java.time.LocalDate;
import garaman.de29.model.HangMuc;
import garaman.de29.model.DongHoaDon;
import garaman.de29.model.ThongKeHangMuc;

public abstract class ThongKeHangMucDAO {

    /** Lọc hóa đơn đã thu theo ngày thanh toán, nhóm dòng theo hạng mục; SUM(số lượng × giá chốt). */
    public abstract List<ThongKeHangMuc> tongHop(LocalDate tu, LocalDate den);

    /** Lấy đúng đối tượng, cùng kỳ và điều kiện đã dùng khi tổng hợp. */
    public abstract List<DongHoaDon> lanDung(HangMuc muc, LocalDate tu, LocalDate den);

    /** Đọc các dòng của hóa đơn được chọn, kèm thông tin đầu hóa đơn. */
    public abstract List<DongHoaDon> chiTietHoaDon(long id);
}
