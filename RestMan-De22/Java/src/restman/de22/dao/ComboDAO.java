package restman.de22.dao;

import java.util.List;
import restman.de22.model.MonAn;
import restman.de22.model.Combo;
import restman.de22.model.MonTrongCombo;

public abstract class ComboDAO {

    /** Tìm theo tên hoặc thể loại. */
    public abstract List<MonAn> timMon(String khoa);

    /** Kiểm tra tên/danh sách; tạo Combo và liên kết món cùng giao dịch, loại trùng món. */
    public abstract Combo luuCombo(String ten, List<MonTrongCombo> ds);
}
