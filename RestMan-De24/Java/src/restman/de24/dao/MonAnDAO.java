package restman.de24.dao;

import java.util.List;
import restman.de24.model.MonAn;

public abstract class MonAnDAO {

    /** Tìm tên món chứa từ khóa. */
    public abstract List<MonAn> timTheoTen(String ten);

    /** Đọc thông tin món theo mã. */
    public abstract MonAn chiTiet(long id);
}
