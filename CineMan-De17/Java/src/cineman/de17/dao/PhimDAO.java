package cineman.de17.dao;

import java.util.List;
import cineman.de17.model.Phim;

public abstract class PhimDAO {

    /** Tìm tên phim chứa từ khóa. */
    public abstract List<Phim> timTheoTen(String ten);

    /** Đọc chi tiết phim theo mã được chọn. */
    public abstract Phim chiTiet(long id);
}
