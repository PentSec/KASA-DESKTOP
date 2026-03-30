package ke0;

/* JADX INFO: compiled from: AppV1Header.java */
/* JADX INFO: loaded from: classes4.dex */
public class a extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private short f80788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f80789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f80790e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private short f80791f;

    public a(byte b11, byte b12, short s11, byte b13) {
        this(b11, b12, s11, b13, (byte) 0, (short) 0);
    }

    @Override // ke0.c
    public byte[] c() {
        byte[] bArr = new byte[8];
        System.arraycopy(super.c(), 0, bArr, 0, 2);
        System.arraycopy(je0.a.b(this.f80788c), 0, bArr, 2, 2);
        bArr[4] = this.f80789d;
        bArr[5] = this.f80790e;
        System.arraycopy(je0.a.b(this.f80791f), 0, bArr, 6, 2);
        return bArr;
    }

    public byte d() {
        return this.f80790e;
    }

    public a(byte b11, byte b12, short s11, byte b13, byte b14, short s12) {
        super(b11, b12);
        this.f80788c = s11;
        this.f80789d = b13;
        this.f80790e = b14;
        this.f80791f = s12;
    }

    public a(c cVar, byte[] bArr) {
        super(cVar.a(), cVar.b());
        this.f80788c = je0.a.d(bArr, 0);
        this.f80789d = bArr[2];
        this.f80790e = bArr[3];
        this.f80791f = je0.a.d(bArr, 4);
    }
}
