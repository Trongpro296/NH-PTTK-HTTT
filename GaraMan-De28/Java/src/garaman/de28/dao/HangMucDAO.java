package garaman.de28.dao;

import java.util.List;
import garaman.de28.model.HangMuc;

public abstract class HangMucDAO {

    /** Tìm cả dịch vụ và phụ tùng có tên chứa từ khóa. */
    public abstract List<HangMuc> timTheoTen(String ten);

    /** Đọc chi tiết theo mã mục được chọn. */
    public abstract HangMuc chiTiet(long id);
}
