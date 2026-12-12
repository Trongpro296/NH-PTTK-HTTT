package shopman.dao;

import java.util.List;
import shopman.model.NhanVien;
import shopman.model.DonHang;
import shopman.model.DongDon;

public abstract class DonHangDAO {

    /** Lọc đơn ở trạng thái CHUA_XUAT. */
    public abstract List<DonHang> chuaXuat();

    /** Liệt kê nhân viên giao hàng. */
    public abstract List<NhanVien> nguoiGiao();

    /** Cập nhật có điều kiện theo mã và trạng thái cũ; chỉ thành công một lần. */
    public abstract DonHang xuat(long id, NhanVien nv);

    /** Lấy dòng đã đặt để in hóa đơn. */
    public abstract List<DongDon> dongDon(long id);
}
