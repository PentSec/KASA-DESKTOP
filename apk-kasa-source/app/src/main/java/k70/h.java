package k70;

/* JADX INFO: compiled from: WebMessage.java */
/* JADX INFO: loaded from: classes6.dex */
public class h extends d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f80685f;

    public h() {
        this.f80672a = "inner web's url";
        this.f80676e = 100;
    }

    public String h() {
        return this.f80685f;
    }

    public void i(String str) {
        this.f80685f = str;
    }

    public String toString() {
        return "WebMessage{webUrl='" + this.f80685f + "', description='" + this.f80672a + "'}";
    }
}
