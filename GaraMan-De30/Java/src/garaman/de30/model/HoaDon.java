package garaman.de30.model;

import java.time.LocalDateTime;

public class HoaDon {
    private long id;
    private PhieuNhan phieu;
    private LocalDateTime ngayLap;
    private String trangThai;
    private LocalDateTime ngayThanhToan;
    private long tongTien;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public PhieuNhan getPhieu() {
        return phieu;
    }

    public void setPhieu(PhieuNhan phieu) {
        this.phieu = phieu;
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

    public LocalDateTime getNgayThanhToan() {
        return ngayThanhToan;
    }

    public void setNgayThanhToan(LocalDateTime ngayThanhToan) {
        this.ngayThanhToan = ngayThanhToan;
    }

    public long getTongTien() {
        return tongTien;
    }

    public void setTongTien(long tongTien) {
        this.tongTien = tongTien;
    }
}
