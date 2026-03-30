package i40;

import java.util.Date;

/* JADX INFO: compiled from: CommonUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {
    public static String a(long j11) {
        return "p" + ((int) (((Math.random() * 9.0d) + 1.0d) * 10000.0d)) + j11;
    }

    public static void b(d40.b bVar, w30.e eVar) {
        bVar.z(eVar.e().k());
        long time = new Date().getTime();
        bVar.A(time);
        bVar.t(a(time));
        bVar.B(eVar.e().f() == null ? "" : j40.b.d(eVar.e().f().toLowerCase()));
        bVar.o(eVar.e().b() != null ? eVar.e().b() : "");
        bVar.x(eVar.e().j());
        bVar.v(eVar.e().g());
        bVar.p(eVar.e().d());
        bVar.q(2);
    }
}
