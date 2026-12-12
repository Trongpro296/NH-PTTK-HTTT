package garaman.dao;

import java.util.List;
import garaman.model.KhachHang;
import garaman.model.NhanVien;
import garaman.model.HangMuc;
import garaman.model.PhieuNhan;
import garaman.model.DongPhieu;

public abstract class TiepNhanDAO {

    /** Tìm khách theo phần tên đã nhập. */
    public abstract List<KhachHang> timKhach(String ten);

    /** Chỉ tạo hồ sơ khi chưa tìm thấy khách. */
    public abstract KhachHang themKhach(KhachHang khach);

    /** Tìm dịch vụ và phụ tùng theo tên. */
    public abstract List<HangMuc> timHangMuc(String ten);

    /** Lọc nhân viên có vai trò KY_THUAT. */
    public abstract List<NhanVien> dsKyThuat();

    /** Kiểm tra người lập, kỹ thuật viên từng dòng dịch vụ, xe và danh sách khác rỗng; ghi phiếu và dòng cùng giao dịch. */
    public abstract PhieuNhan luuPhieu(PhieuNhan phieu, List<DongPhieu> ds);
}
