package shopman.de35.model;

public class KhachHang {
    private long id;
    private String hoTen;
    private String dienThoai;
    private String diaChi;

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

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public KhachHang() {}
    public KhachHang(String ten, String sdt, String diaChi) { this.hoTen=ten; this.dienThoai=sdt; this.diaChi=diaChi; }
}
