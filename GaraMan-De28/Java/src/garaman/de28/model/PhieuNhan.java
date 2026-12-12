package garaman.de28.model;

import java.time.LocalDateTime;

public class PhieuNhan {
    private long id;
    private KhachHang khach;
    private Xe xe;
    private NhanVien nguoiLap;
    private LocalDateTime ngayNhan;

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

    public Xe getXe() {
        return xe;
    }

    public void setXe(Xe xe) {
        this.xe = xe;
    }

    public NhanVien getNguoiLap() {
        return nguoiLap;
    }

    public void setNguoiLap(NhanVien nguoiLap) {
        this.nguoiLap = nguoiLap;
    }

    public LocalDateTime getNgayNhan() {
        return ngayNhan;
    }

    public void setNgayNhan(LocalDateTime ngayNhan) {
        this.ngayNhan = ngayNhan;
    }
}
