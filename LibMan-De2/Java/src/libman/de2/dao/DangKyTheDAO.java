package libman.de2.dao;

import libman.de2.model.DocGia;
import libman.de2.model.TheDocGia;

public abstract class DangKyTheDAO {

    /** Tạo hồ sơ, gắn thẻ với độc giả và lưu cùng giao dịch; trả thẻ có mã. */
    public abstract TheDocGia dangKy(DocGia dg, TheDocGia the);
}
