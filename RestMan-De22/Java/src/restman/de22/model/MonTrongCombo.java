package restman.de22.model;

public class MonTrongCombo {
    private long id;
    private Combo combo;
    private MonAn mon;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Combo getCombo() {
        return combo;
    }

    public void setCombo(Combo combo) {
        this.combo = combo;
    }

    public MonAn getMon() {
        return mon;
    }

    public void setMon(MonAn mon) {
        this.mon = mon;
    }

    public MonTrongCombo() {}
    public MonTrongCombo(MonAn mon) { this.mon=mon; }
}
