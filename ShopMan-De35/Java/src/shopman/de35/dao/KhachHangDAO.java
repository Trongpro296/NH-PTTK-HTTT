package shopman.de35.dao;

import shopman.de35.model.KhachHang;

public abstract class KhachHangDAO {

    /** Kiểm tra thông tin/điện thoại duy nhất; lưu khách và trả đối tượng có mã. */
    public abstract KhachHang dangKy(KhachHang kh);
}
