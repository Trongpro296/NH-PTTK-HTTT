package cineman.de16.model;

public class Ve {
    private long id;
    private HoaDon hoaDon;
    private SuatChieu suat;
    private String ghe;
    private long giaVe;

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

    public SuatChieu getSuat() {
        return suat;
    }

    public void setSuat(SuatChieu suat) {
        this.suat = suat;
    }

    public String getGhe() {
        return ghe;
    }

    public void setGhe(String ghe) {
        this.ghe = ghe;
    }

    public long getGiaVe() {
        return giaVe;
    }

    public void setGiaVe(long giaVe) {
        this.giaVe = giaVe;
    }
}
