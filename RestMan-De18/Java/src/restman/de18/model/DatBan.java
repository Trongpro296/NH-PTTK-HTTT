package restman.de18.model;

import java.time.LocalDateTime;

public class DatBan {
    private long id;
    private Ban ban;
    private LocalDateTime gioHen;
    private LocalDateTime ketThuc;
    private String tenKhach;
    private String dienThoai;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Ban getBan() {
        return ban;
    }

    public void setBan(Ban ban) {
        this.ban = ban;
    }

    public LocalDateTime getGioHen() {
        return gioHen;
    }

    public void setGioHen(LocalDateTime gioHen) {
        this.gioHen = gioHen;
    }

    public LocalDateTime getKetThuc() {
        return ketThuc;
    }

    public void setKetThuc(LocalDateTime ketThuc) {
        this.ketThuc = ketThuc;
    }

    public String getTenKhach() {
        return tenKhach;
    }

    public void setTenKhach(String tenKhach) {
        this.tenKhach = tenKhach;
    }

    public String getDienThoai() {
        return dienThoai;
    }

    public void setDienThoai(String dienThoai) {
        this.dienThoai = dienThoai;
    }
}
