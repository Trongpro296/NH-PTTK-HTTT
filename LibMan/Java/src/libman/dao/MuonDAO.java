package libman.dao;

import java.util.List;
import libman.model.BanSao;
import libman.model.DocGia;
import libman.model.PhieuMuon;
import libman.model.DongMuon;

public abstract class MuonDAO {

    /** Tìm hồ sơ theo mã quét hoặc nhập tay. */
    public abstract DocGia timDocGia(String maThe);

    /** Đọc bản vật lý và kiểm tra khả năng cho mượn. */
    public abstract BanSao timBan(String maVach);

    /** Kiểm tra danh sách khác rỗng và bản chưa được mượn; tạo PhieuMuon, mỗi bản tạo một DongMuon; lưu cùng giao dịch. */
    public abstract PhieuMuon lapPhieu(DocGia dg, List<BanSao> ds);
}
