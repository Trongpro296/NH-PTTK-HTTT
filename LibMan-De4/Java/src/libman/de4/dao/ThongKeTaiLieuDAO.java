package libman.de4.dao;

import java.util.List;
import java.time.LocalDate;
import libman.de4.model.DongMuon;
import libman.de4.model.BanSao;
import libman.de4.model.TaiLieu;
import libman.de4.model.ThongKeTaiLieu;

public abstract class ThongKeTaiLieuDAO {

    /** Nhóm DongMuon theo đầu TaiLieu qua BanSao, đếm số dòng mượn trong kỳ. */
    public abstract List<ThongKeTaiLieu> tongHop(LocalDate tu, LocalDate den);

    /** Lọc đúng đối tượng và khoảng ngày đã dùng ở tổng hợp. */
    public abstract List<DongMuon> lanMuon(TaiLieu tl, LocalDate tu, LocalDate den);

    /** Đọc các dòng cùng phiếu/hóa đơn được chọn, kèm thông tin đầu phiếu. */
    public abstract List<DongMuon> chiTietPhieu(long id);
}
