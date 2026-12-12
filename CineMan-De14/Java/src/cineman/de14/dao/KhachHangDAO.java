package cineman.de14.dao;

import cineman.de14.model.KhachHang;

public abstract class KhachHangDAO {

    /** Kiểm tra thông tin, điện thoại duy nhất; lưu hồ sơ và trả khách có mã. */
    public abstract KhachHang dangKy(KhachHang kh);
}
