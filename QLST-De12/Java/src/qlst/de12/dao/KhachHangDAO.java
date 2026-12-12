package qlst.de12.dao;

import qlst.de12.model.KhachHang;

public abstract class KhachHangDAO {

    /** Kiểm tra thông tin/điện thoại duy nhất; lưu khách và trả đối tượng có mã. */
    public abstract KhachHang dangKy(KhachHang kh);
}
