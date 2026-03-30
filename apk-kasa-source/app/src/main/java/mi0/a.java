package mi0;

import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheRequest;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a implements org.bouncycastle.crypto.h, org.bouncycastle.util.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f82918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f82919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f82920c;

    protected a() {
        this.f82918a = new byte[4];
        this.f82919b = 0;
    }

    @Override // org.bouncycastle.crypto.g
    public void c(byte b11) {
        byte[] bArr = this.f82918a;
        int i11 = this.f82919b;
        int i12 = i11 + 1;
        this.f82919b = i12;
        bArr[i11] = b11;
        if (i12 == bArr.length) {
            p(bArr, 0);
            this.f82919b = 0;
        }
        this.f82920c++;
    }

    @Override // org.bouncycastle.crypto.h
    public int i() {
        return 64;
    }

    protected void l(a aVar) {
        byte[] bArr = aVar.f82918a;
        System.arraycopy(bArr, 0, this.f82918a, 0, bArr.length);
        this.f82919b = aVar.f82919b;
        this.f82920c = aVar.f82920c;
    }

    public void m() {
        long j11 = this.f82920c << 3;
        byte b11 = DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE;
        while (true) {
            c(b11);
            if (this.f82919b == 0) {
                o(j11);
                n();
                return;
            }
            b11 = 0;
        }
    }

    protected abstract void n();

    protected abstract void o(long j11);

    protected abstract void p(byte[] bArr, int i11);

    @Override // org.bouncycastle.crypto.g
    public void reset() {
        this.f82920c = 0L;
        this.f82919b = 0;
        int i11 = 0;
        while (true) {
            byte[] bArr = this.f82918a;
            if (i11 >= bArr.length) {
                return;
            }
            bArr[i11] = 0;
            i11++;
        }
    }

    @Override // org.bouncycastle.crypto.g
    public void update(byte[] bArr, int i11, int i12) {
        int i13 = 0;
        int iMax = Math.max(0, i12);
        if (this.f82919b != 0) {
            int i14 = 0;
            while (true) {
                if (i14 >= iMax) {
                    i13 = i14;
                    break;
                }
                byte[] bArr2 = this.f82918a;
                int i15 = this.f82919b;
                int i16 = i15 + 1;
                this.f82919b = i16;
                int i17 = i14 + 1;
                bArr2[i15] = bArr[i14 + i11];
                if (i16 == 4) {
                    p(bArr2, 0);
                    this.f82919b = 0;
                    i13 = i17;
                    break;
                }
                i14 = i17;
            }
        }
        int i18 = ((iMax - i13) & (-4)) + i13;
        while (i13 < i18) {
            p(bArr, i11 + i13);
            i13 += 4;
        }
        while (i13 < iMax) {
            byte[] bArr3 = this.f82918a;
            int i19 = this.f82919b;
            this.f82919b = i19 + 1;
            bArr3[i19] = bArr[i13 + i11];
            i13++;
        }
        this.f82920c += (long) iMax;
    }

    protected a(a aVar) {
        this.f82918a = new byte[4];
        l(aVar);
    }
}
