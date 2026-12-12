package shopman.de32.dao;

import shopman.de32.model.KhachHang;
import shopman.de32.model.TheThanhVien;

public abstract class KhachHangDAO {

    /** Kiểm tra thông tin/điện thoại; lưu khách và cấp một TheThanhVien cùng giao dịch; trả khách có mã. */
    public abstract KhachHang dangKy(KhachHang kh);
}
