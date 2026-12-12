package restman.de25.dao;

import java.util.List;
import java.time.LocalDate;
import restman.de25.model.PhieuNhap;
import restman.de25.model.DongNhap;
import restman.de25.model.ThongKeNCC;

public abstract class TKNCCDAO {

    /** Lọc ngày nhập và đơn vị; SUM(soLuong) theo NCC, không cộng tiền hay số hóa đơn. */
    public abstract List<ThongKeNCC> tongHop(String dv, LocalDate tu, LocalDate den);

    /** Lấy đúng NCC/kỳ, chỉ phiếu có dòng theo đơn vị đang thống kê. */
    public abstract List<PhieuNhap> lanNhap(long ncc, String dv, LocalDate tu, LocalDate den);

    /** Đọc toàn phiếu nhập được chọn, kèm đơn vị của từng nguyên liệu. */
    public abstract List<DongNhap> chiTietHoaDon(long id);
}
