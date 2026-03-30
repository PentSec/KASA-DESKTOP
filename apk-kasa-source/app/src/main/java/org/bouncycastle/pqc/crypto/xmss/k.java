package org.bouncycastle.pqc.crypto.xmss;

/* JADX INFO: loaded from: classes8.dex */
final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[][] f85402a;

    protected k(j jVar, byte[][] bArr) {
        if (jVar == null) {
            throw new NullPointerException("params == null");
        }
        if (bArr == null) {
            throw new NullPointerException("publicKey == null");
        }
        if (w.k(bArr)) {
            throw new NullPointerException("publicKey byte array == null");
        }
        if (bArr.length != jVar.c()) {
            throw new IllegalArgumentException("wrong publicKey size");
        }
        for (byte[] bArr2 : bArr) {
            if (bArr2.length != jVar.b()) {
                throw new IllegalArgumentException("wrong publicKey format");
            }
        }
        this.f85402a = w.d(bArr);
    }

    protected byte[][] a() {
        return w.d(this.f85402a);
    }
}
