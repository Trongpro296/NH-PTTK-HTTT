package libman.de5.dao;

import java.util.List;
import libman.de5.model.TaiLieu;

public abstract class TaiLieuDAO {

    /** Tìm đầu tài liệu có tên chứa từ khóa. */
    public abstract List<TaiLieu> timTheoTen(String ten);

    /** Đọc đầy đủ đầu tài liệu theo mã được chọn. */
    public abstract TaiLieu chiTiet(long id);
}
