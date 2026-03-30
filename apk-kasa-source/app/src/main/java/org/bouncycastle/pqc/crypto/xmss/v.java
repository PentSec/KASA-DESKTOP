package org.bouncycastle.pqc.crypto.xmss;

/* JADX INFO: loaded from: classes8.dex */
public final class v extends m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t f85459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f85460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f85461e;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final t f85462a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f85463b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private byte[] f85464c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f85465d = null;

        public b(t tVar) {
            this.f85462a = tVar;
        }

        public v e() {
            return new v(this);
        }

        public b f(byte[] bArr) {
            this.f85464c = w.c(bArr);
            return this;
        }

        public b g(byte[] bArr) {
            this.f85463b = w.c(bArr);
            return this;
        }
    }

    private v(b bVar) {
        super(false, bVar.f85462a.b().b());
        t tVar = bVar.f85462a;
        this.f85459c = tVar;
        if (tVar == null) {
            throw new NullPointerException("params == null");
        }
        int iC = tVar.c();
        byte[] bArr = bVar.f85465d;
        if (bArr != null) {
            if (bArr.length != iC + iC) {
                throw new IllegalArgumentException("public key has wrong size");
            }
            this.f85460d = w.g(bArr, 0, iC);
            this.f85461e = w.g(bArr, iC + 0, iC);
            return;
        }
        byte[] bArr2 = bVar.f85463b;
        if (bArr2 == null) {
            this.f85460d = new byte[iC];
        } else {
            if (bArr2.length != iC) {
                throw new IllegalArgumentException("length of root must be equal to length of digest");
            }
            this.f85460d = bArr2;
        }
        byte[] bArr3 = bVar.f85464c;
        if (bArr3 == null) {
            this.f85461e = new byte[iC];
        } else {
            if (bArr3.length != iC) {
                throw new IllegalArgumentException("length of publicSeed must be equal to length of digest");
            }
            this.f85461e = bArr3;
        }
    }

    public t c() {
        return this.f85459c;
    }

    public byte[] d() {
        return w.c(this.f85461e);
    }

    public byte[] e() {
        return w.c(this.f85460d);
    }

    public byte[] f() {
        int iC = this.f85459c.c();
        byte[] bArr = new byte[iC + iC];
        w.e(bArr, this.f85460d, 0);
        w.e(bArr, this.f85461e, iC + 0);
        return bArr;
    }
}
