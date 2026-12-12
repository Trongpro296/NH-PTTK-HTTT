package libman.de3.model;

public class DongNhap {
    private long id;
    private PhieuNhap phieu;
    private TaiLieu taiLieu;
    private int soLuong;
    private long donGia;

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

    public TaiLieu getTaiLieu() {
        return taiLieu;
    }

    public void setTaiLieu(TaiLieu taiLieu) {
        this.taiLieu = taiLieu;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public long getDonGia() {
        return donGia;
    }

    public void setDonGia(long donGia) {
        this.donGia = donGia;
    }
}
