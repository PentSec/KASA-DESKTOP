package org.bouncycastle.pqc.crypto.xmss;

/* JADX INFO: loaded from: classes8.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f85440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f85441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f85442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f85443d;

    public t(int i11, org.bouncycastle.crypto.g gVar) {
        if (i11 < 2) {
            throw new IllegalArgumentException("height must be >= 2");
        }
        if (gVar == null) {
            throw new NullPointerException("digest == null");
        }
        h hVar = new h(new j(gVar));
        this.f85441b = hVar;
        this.f85442c = i11;
        this.f85443d = a();
        this.f85440a = b.b(b().b(), c(), g(), hVar.d().c(), i11);
    }

    private int a() {
        int i11 = 2;
        while (true) {
            int i12 = this.f85442c;
            if (i11 > i12) {
                throw new IllegalStateException("should never happen...");
            }
            if ((i12 - i11) % 2 == 0) {
                return i11;
            }
            i11++;
        }
    }

    protected org.bouncycastle.crypto.g b() {
        return this.f85441b.d().a();
    }

    public int c() {
        return this.f85441b.d().b();
    }

    public int d() {
        return this.f85442c;
    }

    int e() {
        return this.f85443d;
    }

    h f() {
        return this.f85441b;
    }

    public int g() {
        return this.f85441b.d().d();
    }
}
