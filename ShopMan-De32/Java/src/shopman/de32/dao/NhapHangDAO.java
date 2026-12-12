package shopman.de32.dao;

import java.util.List;
import shopman.de32.model.NhaCungCap;
import shopman.de32.model.MatHang;
import shopman.de32.model.PhieuNhap;
import shopman.de32.model.DongNhap;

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
