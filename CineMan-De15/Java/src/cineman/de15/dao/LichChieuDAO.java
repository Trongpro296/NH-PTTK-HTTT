package cineman.de15.dao;

import java.util.List;
import java.time.LocalDateTime;
import cineman.de15.model.Phim;
import cineman.de15.model.PhongChieu;
import cineman.de15.model.SuatChieu;

public abstract class LichChieuDAO {

    /** Lấy phòng không có suất với gioChieu < den và ketThuc > tu. */
    public abstract List<PhongChieu> phongRanh(LocalDateTime tu, LocalDateTime den);

    /** Liệt kê phim có dangChieu = true. */
    public abstract List<Phim> phimDangChieu();

    /** Kiểm tra tên/thời lượng, lưu phim mới và đánh dấu đang chiếu. */
    public abstract Phim themPhim(Phim phim);

    /** Kiểm tra khung giờ/thời lượng; khóa dòng phòng, kiểm tra lại giao nhau rồi lưu trong một giao dịch. */
    public abstract SuatChieu luuSuat(SuatChieu suat);
}
