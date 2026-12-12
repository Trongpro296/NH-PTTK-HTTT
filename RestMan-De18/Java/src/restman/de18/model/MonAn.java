package restman.de18.model;

public class MonAn {
    private long id;
    private String ten;
    private LoaiMon loai;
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

    public LoaiMon getLoai() {
        return loai;
    }

    public void setLoai(LoaiMon loai) {
        this.loai = loai;
    }

    public long getDonGia() {
        return donGia;
    }

    public void setDonGia(long donGia) {
        this.donGia = donGia;
    }

    public MonAn() {}
    public MonAn(String ten, LoaiMon loai, long gia) { this.ten=ten; this.loai=loai; this.donGia=gia; }
}
