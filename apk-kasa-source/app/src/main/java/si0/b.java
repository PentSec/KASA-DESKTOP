package si0;

import org.bouncycastle.crypto.DataLengthException;
import vi0.h0;

/* JADX INFO: loaded from: classes8.dex */
public class b implements org.bouncycastle.crypto.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f88999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f89000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f89001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f89002d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private org.bouncycastle.crypto.c f89003e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f89004f;

    public b(org.bouncycastle.crypto.c cVar) {
        this.f89003e = cVar;
        int blockSize = cVar.getBlockSize();
        this.f89002d = blockSize;
        this.f88999a = new byte[blockSize];
        this.f89000b = new byte[blockSize];
        this.f89001c = new byte[blockSize];
    }

    private int c(byte[] bArr, int i11, byte[] bArr2, int i12) throws IllegalStateException, DataLengthException {
        int i13 = this.f89002d;
        if (i11 + i13 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        }
        System.arraycopy(bArr, i11, this.f89001c, 0, i13);
        int iD = this.f89003e.d(bArr, i11, bArr2, i12);
        for (int i14 = 0; i14 < this.f89002d; i14++) {
            int i15 = i12 + i14;
            bArr2[i15] = (byte) (bArr2[i15] ^ this.f89000b[i14]);
        }
        byte[] bArr3 = this.f89000b;
        this.f89000b = this.f89001c;
        this.f89001c = bArr3;
        return iD;
    }

    private int e(byte[] bArr, int i11, byte[] bArr2, int i12) throws IllegalStateException, DataLengthException {
        if (this.f89002d + i11 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        }
        for (int i13 = 0; i13 < this.f89002d; i13++) {
            byte[] bArr3 = this.f89000b;
            bArr3[i13] = (byte) (bArr3[i13] ^ bArr[i11 + i13]);
        }
        int iD = this.f89003e.d(this.f89000b, 0, bArr2, i12);
        byte[] bArr4 = this.f89000b;
        System.arraycopy(bArr2, i12, bArr4, 0, bArr4.length);
        return iD;
    }

    @Override // org.bouncycastle.crypto.c
    public void a(boolean z11, org.bouncycastle.crypto.e eVar) throws IllegalArgumentException {
        org.bouncycastle.crypto.c cVar;
        boolean z12 = this.f89004f;
        this.f89004f = z11;
        if (eVar instanceof h0) {
            h0 h0Var = (h0) eVar;
            byte[] bArrA = h0Var.a();
            if (bArrA.length != this.f89002d) {
                throw new IllegalArgumentException("initialisation vector must be the same length as block size");
            }
            System.arraycopy(bArrA, 0, this.f88999a, 0, bArrA.length);
            reset();
            if (h0Var.b() == null) {
                if (z12 != z11) {
                    throw new IllegalArgumentException("cannot change encrypting state without providing key.");
                }
                return;
            } else {
                cVar = this.f89003e;
                eVar = h0Var.b();
            }
        } else {
            reset();
            if (eVar == null) {
                if (z12 != z11) {
                    throw new IllegalArgumentException("cannot change encrypting state without providing key.");
                }
                return;
            }
            cVar = this.f89003e;
        }
        cVar.a(z11, eVar);
    }

    @Override // org.bouncycastle.crypto.c
    public String b() {
        return this.f89003e.b() + "/CBC";
    }

    @Override // org.bouncycastle.crypto.c
    public int d(byte[] bArr, int i11, byte[] bArr2, int i12) throws IllegalStateException, DataLengthException {
        return this.f89004f ? e(bArr, i11, bArr2, i12) : c(bArr, i11, bArr2, i12);
    }

    @Override // org.bouncycastle.crypto.c
    public int getBlockSize() {
        return this.f89003e.getBlockSize();
    }

    @Override // org.bouncycastle.crypto.c
    public void reset() {
        byte[] bArr = this.f88999a;
        System.arraycopy(bArr, 0, this.f89000b, 0, bArr.length);
        org.bouncycastle.util.a.u(this.f89001c, (byte) 0);
        this.f89003e.reset();
    }
}
