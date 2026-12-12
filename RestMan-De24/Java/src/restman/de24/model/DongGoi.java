package restman.de24.model;

public class DongGoi {
    private long id;
    private PhieuGoi phieu;
    private MonAn mon;
    private int soLuong;
    private long donGiaChot;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public PhieuGoi getPhieu() {
        return phieu;
    }

    public void setPhieu(PhieuGoi phieu) {
        this.phieu = phieu;
    }

    public MonAn getMon() {
        return mon;
    }

    public void setMon(MonAn mon) {
        this.mon = mon;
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
    public DongGoi() {}
    public DongGoi(MonAn mon) { this.mon = mon; this.donGiaChot = mon.getDonGia(); }
}
