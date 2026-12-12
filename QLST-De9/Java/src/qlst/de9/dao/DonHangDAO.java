package qlst.de9.dao;

import java.util.List;
import qlst.de9.model.NhanVien;
import qlst.de9.model.DonHang;
import qlst.de9.model.DongDon;

public abstract class DonHangDAO {

    /** Lọc các đơn CHUA_XUAT. */
    public abstract List<DonHang> chuaXuat();

    /** Liệt kê nhân viên có vai trò giao hàng. */
    public abstract List<NhanVien> nguoiGiao();

    /** Chỉ đổi CHUA_XUAT sang DA_XUAT và gán người giao khi mã/trạng thái còn khớp; không xuất hai lần. */
    public abstract DonHang xuat(long id, NhanVien nv);

    /** Đọc các dòng và giá bán đã chốt để in hóa đơn. */
    public abstract List<DongDon> dongDon(long id);
}
