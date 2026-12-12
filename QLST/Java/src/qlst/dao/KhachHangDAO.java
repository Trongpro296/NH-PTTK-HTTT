package qlst.dao;

import qlst.model.KhachHang;

public abstract class KhachHangDAO {

    /** Kiểm tra thông tin, lưu hồ sơ và trả thành viên đã có mã. */
    public abstract KhachHang dangKy(KhachHang khach);
}
