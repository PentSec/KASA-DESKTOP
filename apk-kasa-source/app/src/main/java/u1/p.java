package u1;

import java.util.Set;

/* JADX INFO: compiled from: TransportFactoryImpl.java */
/* JADX INFO: loaded from: classes.dex */
final class p implements s1.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<s1.b> f90383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f90384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s f90385c;

    p(Set<s1.b> set, o oVar, s sVar) {
        this.f90383a = set;
        this.f90384b = oVar;
        this.f90385c = sVar;
    }

    @Override // s1.f
    public <T> s1.e<T> a(String str, Class<T> cls, s1.d<T, byte[]> dVar) {
        return b(str, cls, s1.b.b("proto"), dVar);
    }

    @Override // s1.f
    public <T> s1.e<T> b(String str, Class<T> cls, s1.b bVar, s1.d<T, byte[]> dVar) {
        if (this.f90383a.contains(bVar)) {
            return new r(this.f90384b, str, bVar, dVar, this.f90385c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", bVar, this.f90383a));
    }
}
