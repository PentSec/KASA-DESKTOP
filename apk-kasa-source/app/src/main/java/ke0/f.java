package ke0;

/* JADX INFO: compiled from: TMPHeader.java */
/* JADX INFO: loaded from: classes4.dex */
public class f extends e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private short f80807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f80808f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f80809g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f80810h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f80811i;

    public f(byte b11, byte b12, byte b13, byte b14, short s11, byte b15, byte b16, int i11, int i12) {
        super(b11, b12, b13, b14);
        this.f80807e = s11;
        this.f80808f = b15;
        this.f80809g = b16;
        this.f80810h = i11;
        this.f80811i = i12;
    }

    @Override // ke0.e
    public byte[] b() {
        byte[] bArr = new byte[16];
        System.arraycopy(super.b(), 0, bArr, 0, 4);
        System.arraycopy(je0.a.b(this.f80807e), 0, bArr, 4, 2);
        bArr[6] = this.f80808f;
        bArr[7] = this.f80809g;
        System.arraycopy(je0.a.a(this.f80810h), 0, bArr, 8, 4);
        System.arraycopy(je0.a.a(this.f80811i), 0, bArr, 12, 4);
        return bArr;
    }

    public int c() {
        return this.f80811i;
    }

    public byte d() {
        return this.f80809g;
    }

    public short e() {
        return this.f80807e;
    }

    public int f() {
        return this.f80810h;
    }

    public void g(int i11) {
        this.f80811i = i11;
    }

    public f(byte b11, byte b12, byte b13, byte b14, byte[] bArr) {
        super(b11, b12, b13, b14);
        this.f80807e = je0.a.d(bArr, 0);
        this.f80808f = bArr[2];
        this.f80809g = bArr[3];
        this.f80810h = je0.a.c(bArr, 4);
        this.f80811i = je0.a.c(bArr, 8);
    }
}
