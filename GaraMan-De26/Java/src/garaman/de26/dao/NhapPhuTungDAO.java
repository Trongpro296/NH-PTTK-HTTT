package garaman.de26.dao;

import java.util.List;
import garaman.de26.model.NhaCungCap;
import garaman.de26.model.PhieuNhap;
import garaman.de26.model.DongNhap;
import garaman.de26.model.HangMuc;

public abstract class NhapPhuTungDAO {

    /** Tìm nhà cung cấp theo phần tên. */
    public abstract List<NhaCungCap> timNCC(String ten);

    /** Tạo NCC khi chưa có và trả đối tượng có mã. */
    public abstract NhaCungCap themNCC(NhaCungCap ncc);

    /** Tìm theo tên và chỉ lấy loai = PHU_TUNG. */
    public abstract List<HangMuc> timPhuTung(String ten);

    /** Thêm hạng mục mới với loai = PHU_TUNG. */
    public abstract HangMuc themPhuTung(HangMuc pt);

    /** Kiểm tra chỉ nhập phụ tùng; tạo phiếu/dòng cùng giao dịch, tổng = SUM(số lượng × giá nhập). */
    public abstract PhieuNhap luuNhap(NhaCungCap ncc, List<DongNhap> ds);
}
