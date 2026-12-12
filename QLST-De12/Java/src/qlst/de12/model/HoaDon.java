package qlst.de12.model;

import java.time.LocalDateTime;

public class HoaDon {
    private long id;
    private KhachHang khach;
    private LocalDateTime ngayBan;
    private long tongTien;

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

    public LocalDateTime getNgayBan() {
        return ngayBan;
    }

    public void setNgayBan(LocalDateTime ngayBan) {
        this.ngayBan = ngayBan;
    }

    public long getTongTien() {
        return tongTien;
    }

    public void setTongTien(long tongTien) {
        this.tongTien = tongTien;
    }
}
