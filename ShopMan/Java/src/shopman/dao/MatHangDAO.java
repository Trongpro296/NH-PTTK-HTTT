package shopman.dao;

import java.util.List;
import shopman.model.MatHang;

public abstract class MatHangDAO {

    /** Tìm theo tên chứa từ khóa. */
    public abstract List<MatHang> timTheoTen(String ten);

    /** Đọc chi tiết theo mã hàng. */
    public abstract MatHang chiTiet(long id);
}
