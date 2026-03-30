package org.bouncycastle.pqc.crypto.xmss;

/* JADX INFO: loaded from: classes8.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final org.bouncycastle.crypto.g f85374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f85375b;

    protected e(org.bouncycastle.crypto.g gVar, int i11) {
        if (gVar == null) {
            throw new NullPointerException("digest == null");
        }
        this.f85374a = gVar;
        this.f85375b = i11;
    }

    private byte[] d(int i11, byte[] bArr, byte[] bArr2) {
        byte[] bArrP = w.p(i11, this.f85375b);
        this.f85374a.update(bArrP, 0, bArrP.length);
        this.f85374a.update(bArr, 0, bArr.length);
        this.f85374a.update(bArr2, 0, bArr2.length);
        int i12 = this.f85375b;
        byte[] bArr3 = new byte[i12];
        org.bouncycastle.crypto.g gVar = this.f85374a;
        if (gVar instanceof org.bouncycastle.crypto.n) {
            ((org.bouncycastle.crypto.n) gVar).f(bArr3, 0, i12);
        } else {
            gVar.doFinal(bArr3, 0);
        }
        return bArr3;
    }

    protected byte[] a(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i11 = this.f85375b;
        if (length != i11) {
            throw new IllegalArgumentException("wrong key length");
        }
        if (bArr2.length == i11) {
            return d(0, bArr, bArr2);
        }
        throw new IllegalArgumentException("wrong in length");
    }

    protected byte[] b(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i11 = this.f85375b;
        if (length != i11) {
            throw new IllegalArgumentException("wrong key length");
        }
        if (bArr2.length == i11 * 2) {
            return d(1, bArr, bArr2);
        }
        throw new IllegalArgumentException("wrong in length");
    }

    protected byte[] c(byte[] bArr, byte[] bArr2) {
        if (bArr.length != this.f85375b) {
            throw new IllegalArgumentException("wrong key length");
        }
        if (bArr2.length == 32) {
            return d(3, bArr, bArr2);
        }
        throw new IllegalArgumentException("wrong address length");
    }
}
