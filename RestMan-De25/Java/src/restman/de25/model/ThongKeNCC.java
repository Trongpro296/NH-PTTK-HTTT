package restman.de25.model;

import java.math.BigDecimal;

public class ThongKeNCC {
    private long nccId;
    private String nhan;
    private BigDecimal soLuong;

    public long getNccId() {
        return nccId;
    }

    public void setNccId(long nccId) {
        this.nccId = nccId;
    }

    public String getNhan() {
        return nhan;
    }

    public void setNhan(String nhan) {
        this.nhan = nhan;
    }

    public BigDecimal getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(BigDecimal soLuong) {
        this.soLuong = soLuong;
    }
}
