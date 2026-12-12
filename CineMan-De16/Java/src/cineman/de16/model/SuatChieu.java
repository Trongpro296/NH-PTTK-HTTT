package cineman.de16.model;

import java.time.LocalDateTime;

public class SuatChieu {
    private long id;
    private Phim phim;
    private LocalDateTime gioChieu;
    private String phong;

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

    public String getPhong() {
        return phong;
    }

    public void setPhong(String phong) {
        this.phong = phong;
    }
}
