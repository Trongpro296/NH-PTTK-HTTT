package libman.de4.dao;

import libman.de4.model.TheDocGia;
import libman.de4.model.DocGia;

public abstract class DangKyTheDAO {

    /** Tạo hồ sơ, gắn thẻ với độc giả và lưu cùng giao dịch; trả thẻ có mã. */
    public abstract TheDocGia dangKy(DocGia dg, TheDocGia the);
}
