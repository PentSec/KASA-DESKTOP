package ut;

import java.util.zip.CRC32;

/* JADX INFO: compiled from: TUBPPacket.java */
/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte f90967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte f90968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private short f90969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f90970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f90971e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private short f90972f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f90973g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f90974h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected byte[] f90975i;

    public b(byte b11, byte b12, int i11, String str) {
        this(b11, (short) 0, b12, i11, str);
    }

    private void a() {
        CRC32 crc32 = new CRC32();
        crc32.update(this.f90975i);
        int value = (int) crc32.getValue();
        this.f90974h = value;
        System.arraycopy(vb0.a.c(value), 0, this.f90975i, 12, 4);
    }

    private void b() {
        byte[] bArr = this.f90975i;
        byte[] bArr2 = {this.f90967a};
        System.arraycopy(bArr2, 0, bArr, 0, 1);
        bArr2[0] = this.f90968b;
        System.arraycopy(bArr2, 0, bArr, 1, 1);
        byte[] bArrD = vb0.a.d(this.f90969c);
        System.arraycopy(bArrD, 0, bArr, 2, 2);
        bArrD[0] = this.f90970d;
        System.arraycopy(bArrD, 0, bArr, 4, 1);
        bArrD[0] = this.f90971e;
        System.arraycopy(bArrD, 0, bArr, 5, 1);
        System.arraycopy(vb0.a.d(this.f90972f), 0, bArr, 6, 2);
        System.arraycopy(vb0.a.c(this.f90973g), 0, bArr, 8, 4);
        System.arraycopy(vb0.a.c(-1371942843), 0, bArr, 12, 4);
    }

    private int c(int i11) {
        return i11 + 1;
    }

    public byte[] d() {
        return this.f90975i;
    }

    public b(byte b11, short s11, byte b12, int i11, String str) {
        byte[] bytes;
        this.f90975i = new byte[0];
        this.f90967a = b11;
        this.f90968b = (byte) 0;
        this.f90972f = s11;
        if (str != null) {
            bytes = str.getBytes();
            this.f90969c = (short) bytes.length;
        } else {
            this.f90969c = (short) 0;
            bytes = null;
        }
        this.f90970d = b12;
        this.f90971e = (byte) 0;
        this.f90973g = c(i11);
        this.f90974h = -1371942843;
        this.f90975i = new byte[this.f90969c + 16];
        b();
        if (bytes != null) {
            System.arraycopy(bytes, 0, this.f90975i, 16, this.f90969c);
        }
        a();
    }
}
