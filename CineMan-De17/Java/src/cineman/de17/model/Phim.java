package cineman.de17.model;

public class Phim {
    private long id;
    private String ten;
    private int thoiLuong;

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

    public int getThoiLuong() {
        return thoiLuong;
    }

    public void setThoiLuong(int thoiLuong) {
        this.thoiLuong = thoiLuong;
    }
    public Phim() {}
    public Phim(String ten, int thoiLuong) { this.ten = ten; this.thoiLuong = thoiLuong; }
}
