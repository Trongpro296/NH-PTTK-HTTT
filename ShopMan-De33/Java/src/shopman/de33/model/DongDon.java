package shopman.de33.model;

public class DongDon {
    private long id;
    private DonHang don;
    private MatHang hang;
    private int soLuong;
    private long donGiaBan;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public DonHang getDon() {
        return don;
    }

    public void setDon(DonHang don) {
        this.don = don;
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

    public DongDon() {}
    public DongDon(MatHang mh) { this.hang=mh; this.donGiaBan=mh.getDonGia(); }
}
