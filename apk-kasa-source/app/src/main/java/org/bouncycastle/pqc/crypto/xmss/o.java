package org.bouncycastle.pqc.crypto.xmss;

/* JADX INFO: loaded from: classes8.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f85413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t f85414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f85415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f85416d;

    public o(int i11, int i12, org.bouncycastle.crypto.g gVar) {
        this.f85415c = i11;
        this.f85416d = i12;
        this.f85414b = new t(h(i11, i12), gVar);
        this.f85413a = a.b(a().b(), b(), f(), e(), c(), i12);
    }

    private static int h(int i11, int i12) throws IllegalArgumentException {
        if (i11 < 2) {
            throw new IllegalArgumentException("totalHeight must be > 1");
        }
        if (i11 % i12 != 0) {
            throw new IllegalArgumentException("layers must divide totalHeight without remainder");
        }
        int i13 = i11 / i12;
        if (i13 != 1) {
            return i13;
        }
        throw new IllegalArgumentException("height / layers must be greater than 1");
    }

    protected org.bouncycastle.crypto.g a() {
        return this.f85414b.b();
    }

    public int b() {
        return this.f85414b.c();
    }

    public int c() {
        return this.f85415c;
    }

    public int d() {
        return this.f85416d;
    }

    protected int e() {
        return this.f85414b.f().d().c();
    }

    public int f() {
        return this.f85414b.g();
    }

    protected t g() {
        return this.f85414b;
    }
}
