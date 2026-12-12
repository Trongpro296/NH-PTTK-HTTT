package qlst.de9.dao;

import java.util.List;
import qlst.de9.model.MatHang;

public abstract class MatHangDAO {

    /** Tìm tên chứa từ khóa. */
    public abstract List<MatHang> timTheoTen(String ten);

    /** Đọc chi tiết mặt hàng theo mã. */
    public abstract MatHang chiTiet(long id);
}
