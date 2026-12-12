package libman.de2.model;

import java.time.LocalDateTime;

public class PhieuTra {
    private long id;
    private DocGia docGia;
    private LocalDateTime ngayTra;
    private long tongPhat;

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

    public LocalDateTime getNgayTra() {
        return ngayTra;
    }

    public void setNgayTra(LocalDateTime ngayTra) {
        this.ngayTra = ngayTra;
    }

    public long getTongPhat() {
        return tongPhat;
    }

    public void setTongPhat(long tongPhat) {
        this.tongPhat = tongPhat;
    }
}
