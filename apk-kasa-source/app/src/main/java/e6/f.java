package e6;

/* JADX INFO: compiled from: CoalescerFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public final class f {
    public static e a(c cVar, boolean z11, boolean z12) {
        e jVar;
        if (cVar == null) {
            jVar = z11 ? new k() : new h();
        } else {
            jVar = z11 ? new j(cVar) : new g(cVar);
        }
        return z12 ? new i(jVar) : jVar;
    }
}
