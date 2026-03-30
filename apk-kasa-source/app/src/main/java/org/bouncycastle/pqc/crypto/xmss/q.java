package org.bouncycastle.pqc.crypto.xmss;

/* JADX INFO: loaded from: classes8.dex */
public final class q extends n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o f85433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f85434d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f85435e;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final o f85436a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f85437b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private byte[] f85438c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f85439d = null;

        public b(o oVar) {
            this.f85436a = oVar;
        }

        public q e() {
            return new q(this);
        }

        public b f(byte[] bArr) {
            this.f85438c = w.c(bArr);
            return this;
        }

        public b g(byte[] bArr) {
            this.f85437b = w.c(bArr);
            return this;
        }
    }

    private q(b bVar) {
        super(false, bVar.f85436a.a().b());
        o oVar = bVar.f85436a;
        this.f85433c = oVar;
        if (oVar == null) {
            throw new NullPointerException("params == null");
        }
        int iB = oVar.b();
        byte[] bArr = bVar.f85439d;
        if (bArr != null) {
            if (bArr.length != iB + iB) {
                throw new IllegalArgumentException("public key has wrong size");
            }
            this.f85434d = w.g(bArr, 0, iB);
            this.f85435e = w.g(bArr, iB + 0, iB);
            return;
        }
        byte[] bArr2 = bVar.f85437b;
        if (bArr2 == null) {
            this.f85434d = new byte[iB];
        } else {
            if (bArr2.length != iB) {
                throw new IllegalArgumentException("length of root must be equal to length of digest");
            }
            this.f85434d = bArr2;
        }
        byte[] bArr3 = bVar.f85438c;
        if (bArr3 == null) {
            this.f85435e = new byte[iB];
        } else {
            if (bArr3.length != iB) {
                throw new IllegalArgumentException("length of publicSeed must be equal to length of digest");
            }
            this.f85435e = bArr3;
        }
    }

    public o c() {
        return this.f85433c;
    }

    public byte[] d() {
        return w.c(this.f85435e);
    }

    public byte[] e() {
        return w.c(this.f85434d);
    }

    public byte[] f() {
        int iB = this.f85433c.b();
        byte[] bArr = new byte[iB + iB];
        w.e(bArr, this.f85434d, 0);
        w.e(bArr, this.f85435e, iB + 0);
        return bArr;
    }
}
