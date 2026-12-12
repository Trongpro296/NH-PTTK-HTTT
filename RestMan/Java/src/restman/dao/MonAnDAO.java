package restman.dao;

import java.util.List;
import restman.model.MonAn;

public abstract class MonAnDAO {

    /** Tìm món theo phần tên đã nhập. */
    public abstract List<MonAn> timMon(String ten);

    /** Sửa bản ghi theo mã món đã chọn. */
    public abstract void capNhat(MonAn mon);
}
