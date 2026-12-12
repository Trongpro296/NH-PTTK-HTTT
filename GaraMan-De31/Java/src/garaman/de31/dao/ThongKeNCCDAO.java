package garaman.de31.dao;

import java.util.List;
import java.time.LocalDate;
import garaman.de31.model.NhaCungCap;
import garaman.de31.model.PhieuNhap;
import garaman.de31.model.DongNhap;
import garaman.de31.model.ThongKeNCC;

public abstract class ThongKeNCCDAO {

    /** Lọc ngày phiếu nhập, cộng soLuong của các dòng phụ tùng theo NCC; không cộng số hóa đơn hoặc số tiền. */
    public abstract List<ThongKeNCC> tongHop(LocalDate tu, LocalDate den);

    /** Lấy đúng đối tượng, cùng kỳ và điều kiện đã dùng khi tổng hợp. */
    public abstract List<PhieuNhap> lanNhap(NhaCungCap ncc, LocalDate tu, LocalDate den);

    /** Đọc các dòng của hóa đơn được chọn, kèm thông tin đầu hóa đơn. */
    public abstract List<DongNhap> chiTietHoaDon(long id);
}
