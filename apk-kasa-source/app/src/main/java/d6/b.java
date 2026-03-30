package d6;

import d6.c;
import java.sql.Connection;

/* JADX INFO: compiled from: GlobalMaxOnlyStatementCache.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f74434i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    c.e f74435j;

    public b(z5.a aVar, z5.a aVar2, int i11) {
        super(aVar, aVar2);
        this.f74435j = new c.e();
        this.f74434i = i11;
    }

    @Override // d6.c
    void D(Object obj, Connection connection) {
        this.f74435j.e(obj);
    }

    @Override // d6.c
    void d(Object obj, Connection connection) {
        this.f74435j.c(obj);
    }

    @Override // d6.c
    protected c.d m() {
        return new c.i();
    }

    @Override // d6.c
    boolean y(Connection connection) {
        int iL = l();
        int i11 = this.f74434i;
        return iL < i11 || (iL == i11 && this.f74435j.b());
    }
}
