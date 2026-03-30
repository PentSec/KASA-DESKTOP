package org.bouncycastle.crypto.tls;

/* JADX INFO: loaded from: classes8.dex */
class g1 implements f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final byte[] f85134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final a0 f85135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f85136c;

    g1(byte[] bArr, a0 a0Var) {
        if (bArr == null) {
            throw new IllegalArgumentException("'sessionID' cannot be null");
        }
        if (bArr.length > 32) {
            throw new IllegalArgumentException("'sessionID' cannot be longer than 32 bytes");
        }
        this.f85134a = org.bouncycastle.util.a.g(bArr);
        this.f85135b = a0Var;
        this.f85136c = bArr.length > 0 && a0Var != null && a0Var.f();
    }

    @Override // org.bouncycastle.crypto.tls.f1
    public synchronized byte[] a() {
        return this.f85134a;
    }

    @Override // org.bouncycastle.crypto.tls.f1
    public synchronized boolean b() {
        return this.f85136c;
    }

    @Override // org.bouncycastle.crypto.tls.f1
    public synchronized a0 c() {
        a0 a0Var;
        a0Var = this.f85135b;
        return a0Var == null ? null : a0Var.b();
    }

    @Override // org.bouncycastle.crypto.tls.f1
    public synchronized void invalidate() {
        this.f85136c = false;
    }
}
