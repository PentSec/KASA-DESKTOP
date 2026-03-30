package k70;

/* JADX INFO: compiled from: SplashMessage.java */
/* JADX INFO: loaded from: classes6.dex */
public class g extends d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f80682f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f80683g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f80684h;

    public g() {
        this.f80672a = "browser's webUrl";
    }

    public String h() {
        return this.f80683g;
    }

    public String i() {
        return this.f80684h;
    }

    public String j() {
        return this.f80682f;
    }

    public void k(String str) {
        this.f80683g = str;
    }

    public void l(String str) {
        this.f80684h = str;
    }

    public void m(String str) {
        this.f80682f = str;
    }

    public String toString() {
        return "SplashMessage{webUrl='" + this.f80682f + "', deepLinkUrl='" + this.f80683g + "', filePath='" + this.f80684h + "', description='" + this.f80672a + "'}";
    }
}
