package shopman.de37.dao;

import java.util.List;
import shopman.de37.model.KhachHang;
import shopman.de37.model.DonHang;
import shopman.de37.model.DongDon;

public abstract class TheoDoiDAO {

    /** Chỉ liệt kê đơn CHUA_XUAT của khách đang đăng nhập. */
    public abstract List<DonHang> dangDat(KhachHang kh);

    /** Đọc đơn có id và khachId khớp; trạng thái có thể vừa đổi sang DA_XUAT. */
    public abstract DonHang chiTiet(KhachHang kh, long id);

    /** Kiểm tra quyền sở hữu đơn rồi lấy dòng để xem hóa đơn. */
    public abstract List<DongDon> dongDon(KhachHang kh, long id);
}
