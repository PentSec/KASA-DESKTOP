package d20;

/* JADX INFO: compiled from: SOAPRawResponse.java */
/* JADX INFO: loaded from: classes6.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f74293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f74294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Exception f74295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f74296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private org.json.b f74297e;

    public e(int i11, String str, Object obj, org.json.b bVar, Exception exc) {
        this.f74293a = i11;
        this.f74294b = str;
        this.f74296d = obj;
        this.f74297e = bVar;
        this.f74295c = exc;
    }

    public Exception a() {
        return this.f74295c;
    }

    public org.json.b b() {
        return this.f74297e;
    }

    public int c() {
        return this.f74293a;
    }

    public String d() {
        return this.f74294b;
    }
}
