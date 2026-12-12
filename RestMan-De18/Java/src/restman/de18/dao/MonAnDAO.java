package restman.de18.dao;

import java.util.List;
import restman.de18.model.MonAn;
import restman.de18.model.LoaiMon;

public abstract class MonAnDAO {

    /** Lấy danh mục loại món để điền hộp chọn. */
    public abstract List<LoaiMon> dsLoai();

    /** Kiểm tra dữ liệu; INSERT món và trả đối tượng có mã. */
    public abstract MonAn them(MonAn mon);
}
