package restman.de20.dao;

import java.util.List;
import restman.de20.model.DatBan;
import restman.de20.model.HoaDon;
import restman.de20.model.PhieuGoi;
import restman.de20.model.DongGoi;

public abstract class ThanhToanDAO {

    /** Tìm lượt đặt theo tên; đối chiếu điện thoại/giờ/bàn khi trùng tên. */
    public abstract List<DatBan> timBanDat(String ten);

    /** Đọc mọi dòng thuộc các PhieuGoi của lượt đặt; dùng giá chốt. */
    public abstract List<DongGoi> chiTietBan(long banId);

    /** Khóa lượt ăn, chốt tổng các phiếu gọi và tạo/cập nhật hóa đơn XAC_NHAN; không thay hóa đơn đã thu. */
    public abstract HoaDon xacNhan(DatBan ban);

    /** Sau nhận tiền: cập nhật có điều kiện XAC_NHAN → DA_THANH_TOAN và ghi ngayThu; chỉ thành công một lần. */
    public abstract boolean ghiNhanThu(HoaDon hd);
}
