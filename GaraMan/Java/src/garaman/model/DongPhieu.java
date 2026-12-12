package garaman.model;

public class DongPhieu {
    private long id;
    private PhieuNhan phieu;
    private HangMuc hangMuc;
    private int soLuong;
    private NhanVien kyThuatVien;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public PhieuNhan getPhieu() {
        return phieu;
    }

    public void setPhieu(PhieuNhan phieu) {
        this.phieu = phieu;
    }

    public HangMuc getHangMuc() {
        return hangMuc;
    }

    public void setHangMuc(HangMuc hangMuc) {
        this.hangMuc = hangMuc;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public NhanVien getKyThuatVien() {
        return kyThuatVien;
    }

    public void setKyThuatVien(NhanVien kyThuatVien) {
        this.kyThuatVien = kyThuatVien;
    }
}
