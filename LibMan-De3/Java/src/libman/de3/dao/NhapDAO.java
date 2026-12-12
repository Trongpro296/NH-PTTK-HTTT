package libman.de3.dao;

import java.util.List;
import libman.de3.model.NhaCungCap;
import libman.de3.model.PhieuNhap;
import libman.de3.model.DongNhap;
import libman.de3.model.TaiLieu;

public abstract class NhapDAO {

    /** Tìm NCC có tên chứa từ khóa. */
    public abstract List<NhaCungCap> timNCC(String ten);

    /** Tạo NCC khi chưa có, trả NCC có mã. */
    public abstract NhaCungCap themNCC(NhaCungCap ncc);

    /** Đọc đầu tài liệu theo mã quét hoặc nhập tay. */
    public abstract TaiLieu timTaiLieu(String ma);

    /** Thêm đầu tài liệu mới theo mã chưa tồn tại. */
    public abstract TaiLieu themTaiLieu(TaiLieu tl);

    /** Tạo phiếu nhập, gắn và lưu các dòng; tổng tiền = SUM(số lượng × giá); trả hóa đơn để in. */
    public abstract PhieuNhap luuNhap(NhaCungCap ncc, List<DongNhap> ds);
}
