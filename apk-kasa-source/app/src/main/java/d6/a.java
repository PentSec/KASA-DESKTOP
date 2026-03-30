package d6;

import d6.c;
import java.sql.Connection;

/* JADX INFO: compiled from: DoubleMaxStatementCache.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f74430i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    c.e f74431j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f74432k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    c.f f74433l;

    public a(z5.a aVar, z5.a aVar2, int i11, int i12) {
        super(aVar, aVar2);
        this.f74431j = new c.e();
        this.f74430i = i11;
        this.f74432k = i12;
    }

    @Override // d6.c
    void D(Object obj, Connection connection) {
        this.f74431j.e(obj);
        this.f74433l.g(connection).e(obj);
    }

    @Override // d6.c
    void d(Object obj, Connection connection) {
        this.f74431j.c(obj);
        this.f74433l.g(connection).c(obj);
    }

    @Override // d6.c
    protected c.d m() {
        c.f fVar = new c.f();
        this.f74433l = fVar;
        return fVar;
    }

    @Override // d6.c
    boolean y(Connection connection) {
        int iD = this.f74433l.d(connection);
        int i11 = this.f74432k;
        if (iD >= i11) {
            return iD == i11 && this.f74433l.g(connection).b();
        }
        int iL = l();
        int i12 = this.f74430i;
        if (iL >= i12) {
            return iL == i12 && this.f74431j.b();
        }
        return true;
    }
}
