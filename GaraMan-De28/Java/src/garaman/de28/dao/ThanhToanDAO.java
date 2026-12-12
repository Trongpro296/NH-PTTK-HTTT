package garaman.de28.dao;

import java.util.List;
import garaman.de28.model.KhachHang;
import garaman.de28.model.PhieuNhan;
import garaman.de28.model.DongPhieu;
import garaman.de28.model.HangMuc;
import garaman.de28.model.HoaDon;
import garaman.de28.model.DongHoaDon;

public abstract class ThanhToanDAO {

    /** Tìm khách theo tên, đối chiếu điện thoại khi trùng tên. */
    public abstract List<KhachHang> timKhach(String ten);

    /** Lấy các lần sửa chưa có hóa đơn đã thanh toán của khách. */
    public abstract List<PhieuNhan> phieuChuaThu(KhachHang kh);

    /** Đọc các dịch vụ/phụ tùng đã dùng của lần sửa được chọn. */
    public abstract List<DongPhieu> chiTietPhieu(long id);

    /** Tìm mục để bổ sung vào các dòng hóa đơn nháp nếu cần. */
    public abstract List<HangMuc> timHangMuc(String ten);

    /** Chốt giá, tạo/cập nhật hóa đơn và các dòng cùng giao dịch; tổng = SUM(số lượng × giá chốt). */
    public abstract HoaDon xacNhan(PhieuNhan phieu, List<DongHoaDon> ds);

    /** Chỉ sau khi nhận tiền, cập nhật từ XAC_NHAN sang DA_THANH_TOAN và ghi ngày thu; không thu hai lần. */
    public abstract boolean ghiNhanThu(HoaDon hd);
}
