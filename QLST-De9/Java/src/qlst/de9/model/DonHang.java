package qlst.de9.model;

import java.time.LocalDateTime;

public class DonHang {
    private long id;
    private LocalDateTime ngayDat;
    private String trangThai;
    private NhanVien nguoiGiao;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public LocalDateTime getNgayDat() {
        return ngayDat;
    }

    public void setNgayDat(LocalDateTime ngayDat) {
        this.ngayDat = ngayDat;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public NhanVien getNguoiGiao() {
        return nguoiGiao;
    }

    public void setNguoiGiao(NhanVien nguoiGiao) {
        this.nguoiGiao = nguoiGiao;
    }
}
