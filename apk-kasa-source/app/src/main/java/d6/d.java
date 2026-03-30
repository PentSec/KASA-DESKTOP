package d6;

import d6.c;
import java.sql.Connection;

/* JADX INFO: compiled from: PerConnectionMaxOnlyStatementCache.java */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f74471i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    c.f f74472j;

    public d(z5.a aVar, z5.a aVar2, int i11) {
        super(aVar, aVar2);
        this.f74471i = i11;
    }

    @Override // d6.c
    void D(Object obj, Connection connection) {
        this.f74472j.g(connection).e(obj);
    }

    @Override // d6.c
    void d(Object obj, Connection connection) {
        this.f74472j.g(connection).c(obj);
    }

    @Override // d6.c
    protected c.d m() {
        c.f fVar = new c.f();
        this.f74472j = fVar;
        return fVar;
    }

    @Override // d6.c
    boolean y(Connection connection) {
        int iD = this.f74472j.d(connection);
        int i11 = this.f74471i;
        return iD < i11 || (iD == i11 && this.f74472j.g(connection).b());
    }
}
