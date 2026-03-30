package ri0;

import org.bouncycastle.crypto.e;
import org.bouncycastle.crypto.j;

/* JADX INFO: loaded from: classes8.dex */
public class a implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f88326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f88327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f88328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private org.bouncycastle.crypto.c f88329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f88330e;

    public a(org.bouncycastle.crypto.c cVar, int i11) {
        this(cVar, i11, null);
    }

    @Override // org.bouncycastle.crypto.j
    public int a() {
        return this.f88330e;
    }

    @Override // org.bouncycastle.crypto.j
    public String b() {
        return this.f88329d.b();
    }

    @Override // org.bouncycastle.crypto.j
    public void c(byte b11) {
        int i11 = this.f88328c;
        byte[] bArr = this.f88327b;
        if (i11 == bArr.length) {
            this.f88329d.d(bArr, 0, this.f88326a, 0);
            this.f88328c = 0;
        }
        byte[] bArr2 = this.f88327b;
        int i12 = this.f88328c;
        this.f88328c = i12 + 1;
        bArr2[i12] = b11;
    }

    @Override // org.bouncycastle.crypto.j
    public void d(e eVar) {
        reset();
        this.f88329d.a(true, eVar);
    }

    @Override // org.bouncycastle.crypto.j
    public int doFinal(byte[] bArr, int i11) {
        int blockSize = this.f88329d.getBlockSize();
        while (true) {
            int i12 = this.f88328c;
            if (i12 >= blockSize) {
                this.f88329d.d(this.f88327b, 0, this.f88326a, 0);
                System.arraycopy(this.f88326a, 0, bArr, i11, this.f88330e);
                reset();
                return this.f88330e;
            }
            this.f88327b[i12] = 0;
            this.f88328c = i12 + 1;
        }
    }

    @Override // org.bouncycastle.crypto.j
    public void reset() {
        int i11 = 0;
        while (true) {
            byte[] bArr = this.f88327b;
            if (i11 >= bArr.length) {
                this.f88328c = 0;
                this.f88329d.reset();
                return;
            } else {
                bArr[i11] = 0;
                i11++;
            }
        }
    }

    @Override // org.bouncycastle.crypto.j
    public void update(byte[] bArr, int i11, int i12) {
        if (i12 < 0) {
            throw new IllegalArgumentException("Can't have a negative input length!");
        }
        int blockSize = this.f88329d.getBlockSize();
        int i13 = this.f88328c;
        int i14 = blockSize - i13;
        if (i12 > i14) {
            System.arraycopy(bArr, i11, this.f88327b, i13, i14);
            this.f88329d.d(this.f88327b, 0, this.f88326a, 0);
            this.f88328c = 0;
            i12 -= i14;
            i11 += i14;
            while (i12 > blockSize) {
                this.f88329d.d(bArr, i11, this.f88326a, 0);
                i12 -= blockSize;
                i11 += blockSize;
            }
        }
        System.arraycopy(bArr, i11, this.f88327b, this.f88328c, i12);
        this.f88328c += i12;
    }

    public a(org.bouncycastle.crypto.c cVar, int i11, ui0.a aVar) {
        if (i11 % 8 != 0) {
            throw new IllegalArgumentException("MAC size must be multiple of 8");
        }
        this.f88329d = new si0.b(cVar);
        this.f88330e = i11 / 8;
        this.f88326a = new byte[cVar.getBlockSize()];
        this.f88327b = new byte[cVar.getBlockSize()];
        this.f88328c = 0;
    }
}
