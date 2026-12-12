package qlst.model;

public class DongBan {
    private long id;
    private HoaDon hoaDon;
    private MatHang matHang;
    private int soLuong;
    private long donGiaBan;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public HoaDon getHoaDon() {
        return hoaDon;
    }

    public void setHoaDon(HoaDon hoaDon) {
        this.hoaDon = hoaDon;
    }

    public MatHang getMatHang() {
        return matHang;
    }

    public void setMatHang(MatHang matHang) {
        this.matHang = matHang;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public long getDonGiaBan() {
        return donGiaBan;
    }

    public void setDonGiaBan(long donGiaBan) {
        this.donGiaBan = donGiaBan;
    }
}
