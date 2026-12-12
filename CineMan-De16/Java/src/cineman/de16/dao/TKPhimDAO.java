package cineman.de16.dao;

import java.util.List;
import java.time.LocalDate;
import cineman.de16.model.SuatChieu;
import cineman.de16.model.HoaDon;
import cineman.de16.model.Ve;
import cineman.de16.model.DongThongKe;

public abstract class TKPhimDAO {

    /** Lọc HoaDon.ngayLap; SUM(Ve.giaVe) theo phim qua SuatChieu. */
    public abstract List<DongThongKe> tongHop(LocalDate tu, LocalDate den);

    /** Cùng phim/kỳ hóa đơn; nhóm vé theo suất chiếu. */
    public abstract List<DongThongKe> suatTheoPhim(long phimId, LocalDate tu, LocalDate den);

    /** Cùng suất/kỳ; nhóm vé theo hóa đơn, chỉ cộng vé thuộc suất đang chọn. */
    public abstract List<DongThongKe> hoaDonTheoSuat(long suatId, LocalDate tu, LocalDate den);
}
