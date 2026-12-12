package restman.de21.model;

import java.math.BigDecimal;

public class DongNhap {
    private long id;
    private PhieuNhap phieu;
    private NguyenLieu nguyenLieu;
    private BigDecimal soLuong;
    private long donGiaNhap;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public PhieuNhap getPhieu() {
        return phieu;
    }

    public void setPhieu(PhieuNhap phieu) {
        this.phieu = phieu;
    }

    public NguyenLieu getNguyenLieu() {
        return nguyenLieu;
    }

    public void setNguyenLieu(NguyenLieu nguyenLieu) {
        this.nguyenLieu = nguyenLieu;
    }

    public BigDecimal getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(BigDecimal soLuong) {
        this.soLuong = soLuong;
    }

    public long getDonGiaNhap() {
        return donGiaNhap;
    }

    public void setDonGiaNhap(long donGiaNhap) {
        this.donGiaNhap = donGiaNhap;
    }
}
