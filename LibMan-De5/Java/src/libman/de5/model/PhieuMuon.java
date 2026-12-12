package libman.de5.model;

import java.time.LocalDateTime;

public class PhieuMuon {
    private long id;
    private DocGia docGia;
    private LocalDateTime ngayMuon;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public DocGia getDocGia() {
        return docGia;
    }

    public void setDocGia(DocGia docGia) {
        this.docGia = docGia;
    }

    public LocalDateTime getNgayMuon() {
        return ngayMuon;
    }

    public void setNgayMuon(LocalDateTime ngayMuon) {
        this.ngayMuon = ngayMuon;
    }
}
