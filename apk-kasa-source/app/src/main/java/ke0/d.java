package ke0;

/* JADX INFO: compiled from: BusinessPacket.java */
/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f80801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f80802b;

    public d(c cVar, byte[] bArr) {
        this.f80801a = cVar;
        this.f80802b = bArr;
    }

    public c a() {
        return this.f80801a;
    }

    public byte[] b() {
        return this.f80802b;
    }

    public byte[] c() {
        byte[] bArrC = this.f80801a.c();
        byte[] bArr = this.f80802b;
        if (bArr == null || bArr.length <= 0) {
            return bArrC;
        }
        byte[] bArr2 = new byte[bArrC.length + bArr.length];
        System.arraycopy(bArrC, 0, bArr2, 0, bArrC.length);
        byte[] bArr3 = this.f80802b;
        System.arraycopy(bArr3, 0, bArr2, bArrC.length, bArr3.length);
        return bArr2;
    }

    public void d(c cVar) {
        this.f80801a = cVar;
    }

    public void e(byte[] bArr) {
        this.f80802b = bArr;
    }

    public d(byte[] bArr) {
        this.f80801a = new c(bArr[0], bArr[1]);
        byte[] bArr2 = new byte[bArr.length - 2];
        this.f80802b = bArr2;
        System.arraycopy(bArr, 2, bArr2, 0, bArr.length - 2);
    }
}
