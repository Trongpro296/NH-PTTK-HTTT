package libman.de6.dao;

import java.util.List;
import java.time.LocalDate;
import libman.de6.model.NhaCungCap;
import libman.de6.model.PhieuNhap;
import libman.de6.model.DongNhap;
import libman.de6.model.ThongKeNCC;

public abstract class ThongKeNCCDAO {

    /** Nhóm dòng nhập theo NCC của phiếu, cộng soLuong trong kỳ; không cộng số phiếu hoặc số tiền. */
    public abstract List<ThongKeNCC> tongHop(LocalDate tu, LocalDate den);

    /** Lọc đúng đối tượng và khoảng ngày đã dùng ở tổng hợp. */
    public abstract List<PhieuNhap> lanNhap(NhaCungCap ncc, LocalDate tu, LocalDate den);

    /** Đọc các dòng cùng phiếu/hóa đơn được chọn, kèm thông tin đầu phiếu. */
    public abstract List<DongNhap> chiTietHoaDon(long id);
}
