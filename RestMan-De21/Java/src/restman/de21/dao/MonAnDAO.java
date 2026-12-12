package restman.de21.dao;

import java.util.List;
import restman.de21.model.MonAn;

public abstract class MonAnDAO {

    /** Tìm tên món chứa từ khóa. */
    public abstract List<MonAn> timTheoTen(String ten);

    /** Đọc thông tin món theo mã. Trả kèm loại món. */
    public abstract MonAn chiTiet(long id);
}
