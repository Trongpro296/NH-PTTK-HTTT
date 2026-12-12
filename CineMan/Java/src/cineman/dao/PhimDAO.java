package cineman.dao;

import cineman.model.Phim;

public abstract class PhimDAO {

    /** Kiểm tra tên, thời lượng; lưu phim và trả phim có mã. */
    public abstract Phim them(Phim phim);
}
