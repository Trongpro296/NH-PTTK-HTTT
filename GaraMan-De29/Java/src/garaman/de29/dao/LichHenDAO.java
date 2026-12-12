package garaman.de29.dao;

import java.util.List;
import java.time.LocalDate;
import garaman.de29.model.LichHen;

public abstract class LichHenDAO {

    /** Lấy giờ có thể đặt từ cấu hình và khả năng tiếp nhận của gara. */
    public abstract List<String> getKhungGioTrong(LocalDate ngay);

    /** Tìm hoặc tạo khách theo liên hệ, tạo/lưu lịch và trả lịch có mã; kiểm tra lại giờ khi lưu. */
    public abstract LichHen luuLich(LichHen lich);
}
