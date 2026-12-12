package cineman.dao;

import java.util.List;
import cineman.model.Phim;
import cineman.model.SuatChieu;
import cineman.model.Ve;

public abstract class BanVeDAO {

    /** Liệt kê phim có suất đang bán. */
    public abstract List<Phim> dsPhim();

    /** Lấy các giờ chiếu của phim. */
    public abstract List<SuatChieu> dsSuat(Phim phim);

    /** Trừ các ghế đã bán khỏi sơ đồ ghế của phòng. */
    public abstract List<String> gheTrong(SuatChieu suat);

    /** Sau khi thu tiền, ghi hóa đơn và vé, kiểm tra duy nhất suất và ghế. Trả vé kèm hóa đơn để in. */
    public abstract Ve phatHanh(SuatChieu suat, String ghe, String maThe);
}
