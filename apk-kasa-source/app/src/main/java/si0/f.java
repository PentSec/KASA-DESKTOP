package si0;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.l;
import vi0.h0;

/* JADX INFO: loaded from: classes8.dex */
public class f extends l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final org.bouncycastle.crypto.c f89062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f89063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f89064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f89065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f89066f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f89067g;

    public f(org.bouncycastle.crypto.c cVar) {
        super(cVar);
        this.f89062b = cVar;
        int blockSize = cVar.getBlockSize();
        this.f89063c = blockSize;
        this.f89064d = new byte[blockSize];
        this.f89065e = new byte[blockSize];
        this.f89066f = new byte[blockSize];
        this.f89067g = 0;
    }

    private void f() {
        if (this.f89064d.length >= this.f89063c) {
            return;
        }
        int i11 = 0;
        while (true) {
            byte[] bArr = this.f89064d;
            if (i11 == bArr.length) {
                return;
            }
            if (this.f89065e[i11] != bArr[i11]) {
                throw new IllegalStateException("Counter in CTR/SIC mode out of range.");
            }
            i11++;
        }
    }

    private void g(int i11) {
        byte b11;
        int length = this.f89065e.length - i11;
        do {
            length--;
            if (length < 0) {
                return;
            }
            byte[] bArr = this.f89065e;
            b11 = (byte) (bArr[length] + 1);
            bArr[length] = b11;
        } while (b11 == 0);
    }

    @Override // org.bouncycastle.crypto.c
    public void a(boolean z11, org.bouncycastle.crypto.e eVar) throws IllegalArgumentException {
        if (!(eVar instanceof h0)) {
            throw new IllegalArgumentException("CTR/SIC mode requires ParametersWithIV");
        }
        h0 h0Var = (h0) eVar;
        byte[] bArrG = org.bouncycastle.util.a.g(h0Var.a());
        this.f89064d = bArrG;
        int i11 = this.f89063c;
        if (i11 < bArrG.length) {
            throw new IllegalArgumentException("CTR/SIC mode requires IV no greater than: " + this.f89063c + " bytes.");
        }
        int i12 = 8 > i11 / 2 ? i11 / 2 : 8;
        if (i11 - bArrG.length <= i12) {
            if (h0Var.b() != null) {
                this.f89062b.a(true, h0Var.b());
            }
            reset();
        } else {
            throw new IllegalArgumentException("CTR/SIC mode requires IV of at least: " + (this.f89063c - i12) + " bytes.");
        }
    }

    @Override // org.bouncycastle.crypto.c
    public String b() {
        return this.f89062b.b() + "/SIC";
    }

    @Override // org.bouncycastle.crypto.c
    public int d(byte[] bArr, int i11, byte[] bArr2, int i12) throws IllegalStateException, DataLengthException {
        c(bArr, i11, this.f89063c, bArr2, i12);
        return this.f89063c;
    }

    @Override // org.bouncycastle.crypto.l
    protected byte e(byte b11) throws IllegalStateException, DataLengthException {
        int i11 = this.f89067g;
        if (i11 == 0) {
            this.f89062b.d(this.f89065e, 0, this.f89066f, 0);
            byte[] bArr = this.f89066f;
            int i12 = this.f89067g;
            this.f89067g = i12 + 1;
            return (byte) (b11 ^ bArr[i12]);
        }
        byte[] bArr2 = this.f89066f;
        int i13 = i11 + 1;
        this.f89067g = i13;
        byte b12 = (byte) (b11 ^ bArr2[i11]);
        if (i13 == this.f89065e.length) {
            this.f89067g = 0;
            g(0);
            f();
        }
        return b12;
    }

    @Override // org.bouncycastle.crypto.c
    public int getBlockSize() {
        return this.f89062b.getBlockSize();
    }

    @Override // org.bouncycastle.crypto.c
    public void reset() {
        org.bouncycastle.util.a.u(this.f89065e, (byte) 0);
        byte[] bArr = this.f89064d;
        System.arraycopy(bArr, 0, this.f89065e, 0, bArr.length);
        this.f89062b.reset();
        this.f89067g = 0;
    }
}
