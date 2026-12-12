package libman.de2.dao;

import java.util.List;
import libman.de2.model.DocGia;
import libman.de2.model.DongMuon;
import libman.de2.model.PhieuTra;
import libman.de2.model.DongTra;

public abstract class TraDAO {

    /** Tìm độc giả qua mã thẻ quét hoặc nhập tay. */
    public abstract DocGia timDocGia(String maThe);

    /** Lấy các dòng mượn của độc giả chưa có DongTra. */
    public abstract List<DongMuon> dangMuon(DocGia dg);

    /** Lập phiếu nháp, tính tổng tiền phạt để xem trước; chưa ghi CSDL. */
    public abstract PhieuTra lapPhieuTra(DocGia dg, List<DongTra> ds);

    /** Kiểm tra bản thuộc độc giả, chưa trả và phạt không âm; lưu phiếu/dòng cùng giao dịch. */
    public abstract PhieuTra xacNhan(PhieuTra phieu, List<DongTra> ds);
}
