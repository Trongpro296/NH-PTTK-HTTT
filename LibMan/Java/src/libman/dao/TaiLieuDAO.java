package libman.dao;

import java.util.List;
import libman.model.TaiLieu;

public abstract class TaiLieuDAO {

    /** Tìm các tên chứa từ khóa. */
    public abstract List<TaiLieu> timTheoTen(String ten);

    /** Đọc đầu tài liệu theo mã đã chọn. */
    public abstract TaiLieu chiTiet(long id);
}
