package restman.dao;

import java.util.List;
import restman.model.MonAn;
import restman.model.DatBan;
import restman.model.PhieuGoi;
import restman.model.DongGoi;

public abstract class GoiMonDAO {

    /** Tìm các lượt đặt bàn phù hợp. */
    public abstract List<DatBan> timBanDat(String khoa);

    /** Tìm theo tên hoặc thể loại. */
    public abstract List<MonAn> timMon(String khoa);

    /** Tạo PhieuGoi cho bàn đã chọn, gắn các DongGoi vào phiếu và lưu cùng giao dịch; danh sách phải khác rỗng. */
    public abstract PhieuGoi luuPhieu(DatBan ban, List<DongGoi> ds);
}
