package qlst.de7.dao;

import qlst.de7.model.KhachHang;
import qlst.de7.model.TheThanhVien;

public abstract class KhachHangDAO {

    /** Kiểm tra thông tin/điện thoại; lưu khách và cấp một TheThanhVien cùng giao dịch; trả khách có mã. */
    public abstract KhachHang dangKy(KhachHang kh);
}
