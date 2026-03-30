package ke0;

import com.tplink.tmp.enumerate.EnumTMPAppV2PacketType;

/* JADX INFO: compiled from: AppV2Header.java */
/* JADX INFO: loaded from: classes4.dex */
public class b extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private short f80792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f80793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f80794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private short f80795f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f80796g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f80797h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f80798i;

    public b(byte b11, byte b12, short s11, byte b13, byte b14, short s12, int i11, int i12, int i13) {
        super(b11, b12);
        this.f80792c = s11;
        this.f80793d = b13;
        this.f80794e = b14;
        this.f80795f = s12;
        this.f80796g = i11;
        this.f80797h = i12;
        this.f80798i = i13;
    }

    @Override // ke0.c
    public byte[] c() {
        byte[] bArr = new byte[20];
        System.arraycopy(super.c(), 0, bArr, 0, 2);
        System.arraycopy(je0.a.b(this.f80792c), 0, bArr, 2, 2);
        bArr[4] = this.f80793d;
        bArr[5] = this.f80794e;
        System.arraycopy(je0.a.b(this.f80795f), 0, bArr, 6, 2);
        System.arraycopy(je0.a.a(this.f80796g), 0, bArr, 8, 4);
        System.arraycopy(je0.a.a(this.f80797h), 0, bArr, 12, 4);
        System.arraycopy(je0.a.a(this.f80798i), 0, bArr, 16, 4);
        return bArr;
    }

    public int d() {
        return this.f80796g;
    }

    public byte e() {
        return this.f80794e;
    }

    public byte f() {
        return this.f80793d;
    }

    public EnumTMPAppV2PacketType g() {
        byte bF = f();
        return bF != 2 ? bF != 3 ? bF != 4 ? bF != 5 ? EnumTMPAppV2PacketType.TYPE_UNKNOWN : EnumTMPAppV2PacketType.TYPE_DATA_PULL_ACK : EnumTMPAppV2PacketType.TYPE_DATA_PULL : EnumTMPAppV2PacketType.TYPE_DATA_PUSH_ACK : EnumTMPAppV2PacketType.TYPE_DATA_PUSH;
    }

    public int h() {
        return this.f80797h;
    }

    public int i() {
        return this.f80798i;
    }

    public b(c cVar, byte[] bArr) {
        super(cVar.a(), cVar.b());
        this.f80792c = je0.a.d(bArr, 0);
        this.f80793d = bArr[2];
        this.f80794e = bArr[3];
        this.f80795f = je0.a.d(bArr, 4);
        this.f80796g = je0.a.c(bArr, 6);
        this.f80797h = je0.a.c(bArr, 10);
        this.f80798i = je0.a.c(bArr, 14);
    }
}
