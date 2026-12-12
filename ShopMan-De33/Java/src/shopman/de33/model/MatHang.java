package shopman.de33.model;

public class MatHang {
    private long id;
    private String ten;
    private long donGia;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public long getDonGia() {
        return donGia;
    }

    public void setDonGia(long donGia) {
        this.donGia = donGia;
    }

    public MatHang() {}
    public MatHang(String ten, long gia) { this.ten=ten; this.donGia=gia; }
}
