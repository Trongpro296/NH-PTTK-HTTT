package cineman.de16.model;

public class KhachHang {
    private long id;
    private String hoTen;
    private String dienThoai;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getDienThoai() {
        return dienThoai;
    }

    public void setDienThoai(String dienThoai) {
        this.dienThoai = dienThoai;
    }

    public KhachHang() {}
    public KhachHang(String ten, String sdt) { this.hoTen=ten; this.dienThoai=sdt; }
}
