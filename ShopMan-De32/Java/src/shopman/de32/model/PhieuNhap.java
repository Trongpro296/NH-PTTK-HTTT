package shopman.de32.model;

import java.time.LocalDateTime;

public class PhieuNhap {
    private long id;
    private NhaCungCap nhaCungCap;
    private LocalDateTime ngayNhap;
    private long tongTien;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public NhaCungCap getNhaCungCap() {
        return nhaCungCap;
    }

    public void setNhaCungCap(NhaCungCap nhaCungCap) {
        this.nhaCungCap = nhaCungCap;
    }

    public LocalDateTime getNgayNhap() {
        return ngayNhap;
    }

    public void setNgayNhap(LocalDateTime ngayNhap) {
        this.ngayNhap = ngayNhap;
    }

    public long getTongTien() {
        return tongTien;
    }

    public void setTongTien(long tongTien) {
        this.tongTien = tongTien;
    }
}
