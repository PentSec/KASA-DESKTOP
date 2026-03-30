package oj0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
class g implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final BigInteger f84201a;

    g(BigInteger bigInteger) {
        this.f84201a = bigInteger;
    }

    @Override // oj0.a
    public int a() {
        return 1;
    }

    @Override // oj0.a
    public BigInteger b() {
        return this.f84201a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            return this.f84201a.equals(((g) obj).f84201a);
        }
        return false;
    }

    public int hashCode() {
        return this.f84201a.hashCode();
    }
}
