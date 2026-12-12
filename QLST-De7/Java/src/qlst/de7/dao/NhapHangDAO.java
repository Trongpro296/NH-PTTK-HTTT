package qlst.de7.dao;

import java.util.List;
import qlst.de7.model.NhaCungCap;
import qlst.de7.model.MatHang;
import qlst.de7.model.PhieuNhap;
import qlst.de7.model.DongNhap;

public abstract class NhapHangDAO {

    /** Tìm NCC theo phần tên. */
    public abstract List<NhaCungCap> timNCC(String ten);

    /** Lưu NCC mới nếu chưa có, trả đối tượng có mã. */
    public abstract NhaCungCap themNCC(NhaCungCap ncc);

    /** Tìm mặt hàng theo tên. */
    public abstract List<MatHang> timHang(String ten);

    /** Lưu mặt hàng mới rồi chọn để nhập. */
    public abstract MatHang themHang(MatHang hang);

    /** Kiểm tra phiếu, tạo phiếu/các dòng trong một giao dịch; tổng = SUM(số lượng × giá nhập); trả phiếu để in. */
    public abstract PhieuNhap luuNhap(NhaCungCap ncc, List<DongNhap> ds);
}
