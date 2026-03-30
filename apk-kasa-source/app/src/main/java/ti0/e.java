package ti0;

import java.lang.reflect.Array;
import org.bouncycastle.util.f;

/* JADX INFO: loaded from: classes8.dex */
public class e implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f90140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long[][] f90141b;

    @Override // ti0.c
    public void a(byte[] bArr) {
        long[] jArr = this.f90141b[bArr[15] & 255];
        long j11 = jArr[0];
        long j12 = jArr[1];
        for (int i11 = 14; i11 >= 0; i11--) {
            long[] jArr2 = this.f90141b[bArr[i11] & 255];
            long j13 = j12 << 56;
            j12 = ((j12 >>> 8) | (j11 << 56)) ^ jArr2[1];
            j11 = (((((j11 >>> 8) ^ jArr2[0]) ^ j13) ^ (j13 >>> 1)) ^ (j13 >>> 2)) ^ (j13 >>> 7);
        }
        f.l(j11, bArr, 0);
        f.l(j12, bArr, 8);
    }

    @Override // ti0.c
    public void init(byte[] bArr) {
        if (this.f90141b == null) {
            this.f90141b = (long[][]) Array.newInstance((Class<?>) Long.TYPE, 256, 2);
        } else if (org.bouncycastle.util.a.c(this.f90140a, bArr)) {
            return;
        }
        byte[] bArrG = org.bouncycastle.util.a.g(bArr);
        this.f90140a = bArrG;
        d.b(bArrG, this.f90141b[1]);
        long[] jArr = this.f90141b[1];
        d.g(jArr, jArr);
        for (int i11 = 2; i11 < 256; i11 += 2) {
            long[][] jArr2 = this.f90141b;
            d.d(jArr2[i11 >> 1], jArr2[i11]);
            long[][] jArr3 = this.f90141b;
            d.o(jArr3[i11], jArr3[1], jArr3[i11 + 1]);
        }
    }
}
