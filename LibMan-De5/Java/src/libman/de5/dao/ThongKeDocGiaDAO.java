package libman.de5.dao;

import java.util.List;
import java.time.LocalDate;
import libman.de5.model.DocGia;
import libman.de5.model.PhieuMuon;
import libman.de5.model.DongMuon;
import libman.de5.model.ThongKeDocGia;

public abstract class ThongKeDocGiaDAO {

    /** Nhóm PhieuMuon theo độc giả, đếm số phiếu trong kỳ; không đếm số bản. */
    public abstract List<ThongKeDocGia> tongHop(LocalDate tu, LocalDate den);

    /** Lọc đúng đối tượng và khoảng ngày đã dùng ở tổng hợp. */
    public abstract List<PhieuMuon> lanMuon(DocGia dg, LocalDate tu, LocalDate den);

    /** Đọc các dòng cùng phiếu/hóa đơn được chọn, kèm thông tin đầu phiếu. */
    public abstract List<DongMuon> chiTietPhieu(long id);
}
