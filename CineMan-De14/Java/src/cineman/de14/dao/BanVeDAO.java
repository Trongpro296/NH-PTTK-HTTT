package cineman.de14.dao;

import java.util.List;
import cineman.de14.model.Phim;
import cineman.de14.model.SuatChieu;
import cineman.de14.model.Ve;

public abstract class BanVeDAO {

    /** Tìm phim theo tên, chỉ chọn phim có suất đang bán. */
    public abstract List<Phim> timPhim(String ten);

    /** Lấy giờ chiếu đang bán của phim. */
    public abstract List<SuatChieu> dsSuat(Phim phim);

    /** Trừ các ghế đã bán khỏi sơ đồ ghế cấu hình của phòng. */
    public abstract List<String> gheTrong(SuatChieu suat);

    /** Sau thu tiền: kiểm tra ghế; mã thẻ là id khách, gắn khách hoặc NULL; lưu hóa đơn/vé cùng giao dịch. */
    public abstract Ve phatHanh(SuatChieu suat, String ghe, String maThe);
}
