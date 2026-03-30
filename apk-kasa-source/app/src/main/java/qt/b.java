package qt;

/* JADX INFO: compiled from: DownloadResult.java */
/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f87292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f87293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Exception f87294c;

    public b(String str, String str2) {
        this.f87292a = str;
        this.f87293b = str2;
    }

    public String a() {
        return this.f87292a;
    }

    public Exception b() {
        Exception exc = this.f87294c;
        return (exc == null && this.f87293b == null) ? new Exception("no file uri") : exc;
    }

    public String c() {
        return this.f87293b;
    }

    public boolean d() {
        return this.f87294c != null || this.f87293b == null;
    }

    public String toString() {
        return "DownloadResult{deviceIdMD5='" + this.f87292a + "', fileUri='" + this.f87293b + "', exception=" + this.f87294c + '}';
    }

    public b(String str, Exception exc) {
        this.f87292a = str;
        this.f87294c = exc;
    }

    public b(String str, String str2, Exception exc) {
        this.f87292a = str;
        this.f87293b = str2;
        this.f87294c = exc;
    }
}
