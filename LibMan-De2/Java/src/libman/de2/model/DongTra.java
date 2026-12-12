package libman.de2.model;

public class DongTra {
    private long id;
    private PhieuTra phieu;
    private DongMuon dongMuon;
    private long tienPhat;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public PhieuTra getPhieu() {
        return phieu;
    }

    public void setPhieu(PhieuTra phieu) {
        this.phieu = phieu;
    }

    public DongMuon getDongMuon() {
        return dongMuon;
    }

    public void setDongMuon(DongMuon dongMuon) {
        this.dongMuon = dongMuon;
    }

    public long getTienPhat() {
        return tienPhat;
    }

    public void setTienPhat(long tienPhat) {
        this.tienPhat = tienPhat;
    }
}
