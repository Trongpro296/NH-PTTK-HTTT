package garaman.de31.model;

import java.time.LocalDateTime;

public class LichHen {
    private long id;
    private KhachHang khach;
    private LocalDateTime gioHen;
    private String tenLienHe;
    private String sdtLienHe;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public KhachHang getKhach() {
        return khach;
    }

    public void setKhach(KhachHang khach) {
        this.khach = khach;
    }

    public LocalDateTime getGioHen() {
        return gioHen;
    }

    public void setGioHen(LocalDateTime gioHen) {
        this.gioHen = gioHen;
    }

    public String getTenLienHe() {
        return tenLienHe;
    }

    public void setTenLienHe(String tenLienHe) {
        this.tenLienHe = tenLienHe;
    }

    public String getSdtLienHe() {
        return sdtLienHe;
    }

    public void setSdtLienHe(String sdtLienHe) {
        this.sdtLienHe = sdtLienHe;
    }
}
