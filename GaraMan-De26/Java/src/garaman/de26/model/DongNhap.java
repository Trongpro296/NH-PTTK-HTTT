package garaman.de26.model;

public class DongNhap {
    private long id;
    private PhieuNhap phieu;
    private HangMuc hangMuc;
    private int soLuong;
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

    public long getDonGiaNhap() {
        return donGiaNhap;
    }

    public void setDonGiaNhap(long donGiaNhap) {
        this.donGiaNhap = donGiaNhap;
    }
}
