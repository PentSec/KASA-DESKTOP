package w5;

/* JADX INFO: compiled from: StrongIdHashKey.java */
/* JADX INFO: loaded from: classes2.dex */
final class g extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Object f92013b;

    public g(Object obj, e eVar) {
        super(eVar);
        this.f92013b = obj;
    }

    @Override // w5.a
    public Object a() {
        return this.f92013b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.f91998a.b(this.f92013b, ((g) obj).f92013b);
        }
        return false;
    }

    public int hashCode() {
        return this.f91998a.a(this.f92013b);
    }
}
