package libman.de2.model;

public class DongMuon {
    private long id;
    private PhieuMuon phieu;
    private BanSao ban;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public PhieuMuon getPhieu() {
        return phieu;
    }

    public void setPhieu(PhieuMuon phieu) {
        this.phieu = phieu;
    }

    public BanSao getBan() {
        return ban;
    }

    public void setBan(BanSao ban) {
        this.ban = ban;
    }
}
