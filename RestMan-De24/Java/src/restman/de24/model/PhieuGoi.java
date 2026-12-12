package restman.de24.model;

import java.time.LocalDateTime;

public class PhieuGoi {
    private long id;
    private DatBan datBan;
    private LocalDateTime thoiDiem;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public DatBan getDatBan() {
        return datBan;
    }

    public void setDatBan(DatBan datBan) {
        this.datBan = datBan;
    }

    public LocalDateTime getThoiDiem() {
        return thoiDiem;
    }

    public void setThoiDiem(LocalDateTime thoiDiem) {
        this.thoiDiem = thoiDiem;
    }
}
