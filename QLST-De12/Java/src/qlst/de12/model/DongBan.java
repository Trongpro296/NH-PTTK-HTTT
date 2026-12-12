package qlst.de12.model;

public class DongBan {
    private long id;
    private HoaDon hoaDon;
    private MatHang hang;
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

    public MatHang getHang() {
        return hang;
    }

    public void setHang(MatHang hang) {
        this.hang = hang;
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
