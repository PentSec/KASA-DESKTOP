package je0;

/* JADX INFO: compiled from: TMPResponse.java */
/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f79988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f79989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f79990c;

    public e(int i11, String str, byte[] bArr) {
        this.f79988a = i11;
        this.f79989b = str;
        this.f79990c = bArr;
    }

    public int a() {
        return this.f79988a;
    }

    public String b() {
        return this.f79989b;
    }

    public byte[] c() {
        return this.f79990c;
    }

    public e(int i11) {
        this.f79988a = i11;
        this.f79989b = c.f79985g.get(Integer.valueOf(i11));
    }

    public e(int i11, String str) {
        this.f79988a = i11;
        this.f79989b = str;
    }
}
