package garaman.dao;

import java.util.List;
import java.time.LocalDate;
import garaman.model.LichHen;

public abstract class LichHenDAO {

    /** Lấy các giờ có thể đặt trong ngày được chọn. */
    public abstract List<String> getKhungGioTrong(LocalDate ngay);

    /** Tìm hoặc tạo khách theo liên hệ, tạo và lưu lịch; trả lịch có mã. */
    public abstract LichHen luuLich(LichHen lich);
}
