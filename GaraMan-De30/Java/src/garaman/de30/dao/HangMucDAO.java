package garaman.de30.dao;

import java.util.List;
import garaman.de30.model.HangMuc;

public abstract class HangMucDAO {

    /** Tìm cả dịch vụ và phụ tùng có tên chứa từ khóa. */
    public abstract List<HangMuc> timTheoTen(String ten);

    /** Đọc chi tiết theo mã mục được chọn. */
    public abstract HangMuc chiTiet(long id);
}
