package shopman.de32.model;

import java.time.LocalDate;

public class TheThanhVien {
    private long id;
    private KhachHang khach;
    private LocalDate ngayCap;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public KhachHang getKhach() {
        return khach;
    }

    public void setKhach(KhachHang khach) {
        this.khach = khach;
    }

    public LocalDate getNgayCap() {
        return ngayCap;
    }

    public void setNgayCap(LocalDate ngayCap) {
        this.ngayCap = ngayCap;
    }
}
