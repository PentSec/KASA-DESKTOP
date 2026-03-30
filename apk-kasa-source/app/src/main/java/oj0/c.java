package oj0;

/* JADX INFO: loaded from: classes8.dex */
class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final int[] f84198a;

    c(int[] iArr) {
        this.f84198a = org.bouncycastle.util.a.i(iArr);
    }

    @Override // oj0.e
    public int[] a() {
        return org.bouncycastle.util.a.i(this.f84198a);
    }

    @Override // oj0.e
    public int b() {
        return this.f84198a[r0.length - 1];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            return org.bouncycastle.util.a.e(this.f84198a, ((c) obj).f84198a);
        }
        return false;
    }

    public int hashCode() {
        return org.bouncycastle.util.a.y(this.f84198a);
    }
}
