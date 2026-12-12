package qlst.de8.dao;

import java.util.List;
import qlst.de8.model.KhachHang;
import qlst.de8.model.DonHang;
import qlst.de8.model.DongDon;
import qlst.de8.model.MatHang;

public abstract class DatHangDAO {

    /** Tìm các mặt hàng có tên chứa từ khóa. */
    public abstract List<MatHang> timHang(String ten);

    /** Lấy khách từ phiên; kiểm tra giỏ, chốt giá từ danh mục, tính tổng và lưu đơn/dòng cùng giao dịch ở trạng thái CHUA_XUAT. */
    public abstract DonHang luuDon(KhachHang kh, List<DongDon> ds);
}
