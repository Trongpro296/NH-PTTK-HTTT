package qlst.de8.dao;

import java.util.List;
import qlst.de8.model.MatHang;

public abstract class MatHangDAO {

    /** Tìm tên chứa từ khóa. */
    public abstract List<MatHang> timTheoTen(String ten);

    /** Lấy hàng theo mã để điền biểu mẫu sửa. */
    public abstract MatHang chiTiet(long id);

    /** Kiểm tra dữ liệu; UPDATE theo id hiện có, kiểm tra đúng một dòng; không INSERT và không sửa giá dòng cũ. */
    public abstract boolean capNhat(MatHang mh);
}
