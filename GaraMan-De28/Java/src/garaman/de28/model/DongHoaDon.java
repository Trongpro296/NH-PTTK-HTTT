package garaman.de28.model;

public class DongHoaDon {
    private long id;
    private HoaDon hoaDon;
    private HangMuc hangMuc;
    private int soLuong;
    private long donGiaChot;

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

    public HangMuc getHangMuc() {
        return hangMuc;
    }

    public void setHangMuc(HangMuc hangMuc) {
        this.hangMuc = hangMuc;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public long getDonGiaChot() {
        return donGiaChot;
    }

    public void setDonGiaChot(long donGiaChot) {
        this.donGiaChot = donGiaChot;
    }
}
