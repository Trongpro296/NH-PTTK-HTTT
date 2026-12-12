package restman.de18.dao;

import java.util.List;
import java.time.LocalDateTime;
import restman.de18.model.Ban;
import restman.de18.model.DatBan;

public abstract class DatBanDAO {

    /** Tính giờ kết thúc theo ca 2 giờ của mẫu; lấy bàn không có lượt đặt giao khoảng. */
    public abstract List<Ban> banTrong(LocalDateTime gio);

    /** Kiểm tra liên hệ; khóa bàn, kiểm tra lại giao nhau rồi tạo lượt đặt cùng giao dịch. */
    public abstract DatBan luuDat(DatBan dat);
}
