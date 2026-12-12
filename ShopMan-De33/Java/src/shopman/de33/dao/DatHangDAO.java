package shopman.de33.dao;

import java.util.List;
import shopman.de33.model.KhachHang;
import shopman.de33.model.DonHang;
import shopman.de33.model.DongDon;
import shopman.de33.model.MatHang;

public abstract class DatHangDAO {

    /** Tìm các mặt hàng có tên chứa từ khóa. */
    public abstract List<MatHang> timHang(String ten);

    /** Lấy khách từ phiên; kiểm tra giỏ, chốt giá từ danh mục, tính tổng và lưu đơn/dòng cùng giao dịch ở trạng thái CHUA_XUAT. */
    public abstract DonHang luuDon(KhachHang kh, List<DongDon> ds);
}
