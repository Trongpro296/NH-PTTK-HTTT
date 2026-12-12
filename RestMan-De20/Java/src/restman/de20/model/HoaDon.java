package restman.de20.model;

import java.time.LocalDateTime;

public class HoaDon {
    private long id;
    private DatBan datBan;
    private LocalDateTime ngayLap;
    private String trangThai;
    private LocalDateTime ngayThu;
    private long tongTien;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public DatBan getDatBan() {
        return datBan;
    }

    public void setDatBan(DatBan datBan) {
        this.datBan = datBan;
    }

    public LocalDateTime getNgayLap() {
        return ngayLap;
    }

    public void setNgayLap(LocalDateTime ngayLap) {
        this.ngayLap = ngayLap;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public LocalDateTime getNgayThu() {
        return ngayThu;
    }

    public void setNgayThu(LocalDateTime ngayThu) {
        this.ngayThu = ngayThu;
    }

    public long getTongTien() {
        return tongTien;
    }

    public void setTongTien(long tongTien) {
        this.tongTien = tongTien;
    }
}
