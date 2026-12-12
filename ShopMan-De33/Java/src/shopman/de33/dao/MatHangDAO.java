package shopman.de33.dao;

import shopman.de33.model.MatHang;

public abstract class MatHangDAO {

    /** Kiểm tra tên/giá, INSERT mặt hàng và trả đối tượng có mã. */
    public abstract MatHang them(MatHang mh);
}
