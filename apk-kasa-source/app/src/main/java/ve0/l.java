package ve0;

/* JADX INFO: compiled from: Subscription.java */
/* JADX INFO: loaded from: classes7.dex */
final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f91463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final j f91464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f91465c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    volatile boolean f91466d = true;

    l(Object obj, j jVar, int i11) {
        this.f91463a = obj;
        this.f91464b = jVar;
        this.f91465c = i11;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f91463a == lVar.f91463a && this.f91464b.equals(lVar.f91464b);
    }

    public int hashCode() {
        return this.f91463a.hashCode() + this.f91464b.f91460d.hashCode();
    }
}
