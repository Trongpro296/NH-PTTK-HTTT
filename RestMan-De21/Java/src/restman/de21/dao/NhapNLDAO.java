package restman.de21.dao;

import java.util.List;
import restman.de21.model.NhaCungCap;
import restman.de21.model.NguyenLieu;
import restman.de21.model.PhieuNhap;
import restman.de21.model.DongNhap;

public abstract class NhapNLDAO {

    /** Tìm NCC theo phần tên. */
    public abstract List<NhaCungCap> timNCC(String ten);

    /** Lưu NCC mới và trả mã. */
    public abstract NhaCungCap themNCC(NhaCungCap ncc);

    /** Tìm nguyên liệu theo tên, kèm đơn vị và giá nhập. */
    public abstract List<NguyenLieu> timNL(String ten);

    /** Lưu nguyên liệu mới cùng đơn vị/giá nhập. */
    public abstract NguyenLieu themNL(NguyenLieu nl);

    /** Kiểm tra phiếu; chốt giá từ NguyenLieu, tạo phiếu/dòng cùng giao dịch; tổng làm tròn tới đồng. */
    public abstract PhieuNhap luuNhap(NhaCungCap ncc, List<DongNhap> ds);
}
