package d6;

import java.sql.Connection;

/* JADX INFO: compiled from: ValueIdentityStatementCacheKey.java */
/* JADX INFO: loaded from: classes3.dex */
final class f extends e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f74484j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static f f74483l = new f();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final e6.e f74482k = e6.f.a(new a(), true, false);

    /* JADX INFO: compiled from: ValueIdentityStatementCacheKey.java */
    static class a implements e6.c {
        a() {
        }

        @Override // e6.c
        public boolean a(Object obj, Object obj2) {
            return e.a((e) obj, obj2);
        }

        @Override // e6.c
        public int b(Object obj) {
            return ((f) obj).f74484j;
        }
    }

    f() {
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static d6.e e(java.sql.Connection r11, java.lang.reflect.Method r12, java.lang.Object[] r13) {
        /*
            Method dump skipped, instruction units count: 211
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d6.f.e(java.sql.Connection, java.lang.reflect.Method, java.lang.Object[]):d6.e");
    }

    @Override // d6.e
    void d(Connection connection, String str, boolean z11, int i11, int i12, int[] iArr, String[] strArr, Integer num, Integer num2) {
        super.d(connection, str, z11, i11, i12, iArr, strArr, num, num2);
        this.f74484j = e.c(this);
    }
}
