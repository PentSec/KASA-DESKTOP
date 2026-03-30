package oj0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final a f84199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final e f84200b;

    d(a aVar, e eVar) {
        this.f84199a = aVar;
        this.f84200b = eVar;
    }

    @Override // oj0.a
    public int a() {
        return this.f84199a.a() * this.f84200b.b();
    }

    @Override // oj0.a
    public BigInteger b() {
        return this.f84199a.b();
    }

    @Override // oj0.f
    public e c() {
        return this.f84200b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f84199a.equals(dVar.f84199a) && this.f84200b.equals(dVar.f84200b);
    }

    public int hashCode() {
        return this.f84199a.hashCode() ^ org.bouncycastle.util.d.a(this.f84200b.hashCode(), 16);
    }
}
