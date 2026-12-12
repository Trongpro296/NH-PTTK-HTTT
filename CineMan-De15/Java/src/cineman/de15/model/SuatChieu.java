package cineman.de15.model;

import java.time.LocalDateTime;

public class SuatChieu {
    private long id;
    private Phim phim;
    private LocalDateTime gioChieu;
    private LocalDateTime ketThuc;
    private PhongChieu phong;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Phim getPhim() {
        return phim;
    }

    public void setPhim(Phim phim) {
        this.phim = phim;
    }

    public LocalDateTime getGioChieu() {
        return gioChieu;
    }

    public void setGioChieu(LocalDateTime gioChieu) {
        this.gioChieu = gioChieu;
    }

    public LocalDateTime getKetThuc() {
        return ketThuc;
    }

    public void setKetThuc(LocalDateTime ketThuc) {
        this.ketThuc = ketThuc;
    }

    public PhongChieu getPhong() {
        return phong;
    }

    public void setPhong(PhongChieu phong) {
        this.phong = phong;
    }
}
