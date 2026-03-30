package org.bouncycastle.crypto.tls;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes8.dex */
abstract class c implements n0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static long f85074h = org.bouncycastle.util.j.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private org.bouncycastle.crypto.prng.g f85075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SecureRandom f85076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private z f85077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private w f85078d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private w f85079e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f1 f85080f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Object f85081g = null;

    c(SecureRandom secureRandom, z zVar) {
        org.bouncycastle.crypto.g gVarN = i1.n((short) 4);
        byte[] bArr = new byte[gVarN.g()];
        secureRandom.nextBytes(bArr);
        org.bouncycastle.crypto.prng.c cVar = new org.bouncycastle.crypto.prng.c(gVarN);
        this.f85075a = cVar;
        cVar.a(f());
        this.f85075a.a(org.bouncycastle.util.j.a());
        this.f85075a.b(bArr);
        this.f85076b = secureRandom;
        this.f85077c = zVar;
    }

    private static synchronized long f() {
        long j11;
        j11 = f85074h + 1;
        f85074h = j11;
        return j11;
    }

    @Override // org.bouncycastle.crypto.tls.n0
    public w a() {
        return this.f85078d;
    }

    @Override // org.bouncycastle.crypto.tls.n0
    public w b() {
        return this.f85079e;
    }

    @Override // org.bouncycastle.crypto.tls.n0
    public SecureRandom c() {
        return this.f85076b;
    }

    @Override // org.bouncycastle.crypto.tls.n0
    public org.bouncycastle.crypto.prng.g d() {
        return this.f85075a;
    }

    @Override // org.bouncycastle.crypto.tls.n0
    public z e() {
        return this.f85077c;
    }

    void g(w wVar) {
        this.f85078d = wVar;
    }

    void h(f1 f1Var) {
        this.f85080f = f1Var;
    }

    void i(w wVar) {
        this.f85079e = wVar;
    }
}
