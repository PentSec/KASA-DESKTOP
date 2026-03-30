package ke0;

/* JADX INFO: compiled from: TMPPacket.java */
/* JADX INFO: loaded from: classes4.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f80812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f80813b;

    public g() {
    }

    public byte[] a() {
        return this.f80813b;
    }

    public e b() {
        return this.f80812a;
    }

    public short c() {
        byte[] bArr = this.f80813b;
        return (short) (bArr == null ? 0 : bArr.length);
    }

    public byte[] d() {
        e eVar = this.f80812a;
        byte[] bArrB = eVar == null ? new byte[4] : eVar.b();
        byte[] bArr = this.f80813b;
        if (bArr == null || bArr.length <= 0) {
            return bArrB;
        }
        byte[] bArr2 = new byte[bArrB.length + bArr.length];
        System.arraycopy(bArrB, 0, bArr2, 0, bArrB.length);
        byte[] bArr3 = this.f80813b;
        System.arraycopy(bArr3, 0, bArr2, bArrB.length, bArr3.length);
        return bArr2;
    }

    public void e(e eVar) {
        this.f80812a = eVar;
    }

    public g(e eVar) {
        this.f80812a = eVar;
    }

    public g(e eVar, byte[] bArr) {
        this.f80812a = eVar;
        this.f80813b = bArr;
    }
}
