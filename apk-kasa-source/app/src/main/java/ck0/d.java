package ck0;

import ii0.w;
import java.io.IOException;
import org.bouncycastle.pqc.crypto.xmss.q;
import org.bouncycastle.pqc.crypto.xmss.v;
import uj0.i;
import uj0.j;
import uj0.k;
import uj0.m;
import uj0.o;

/* JADX INFO: loaded from: classes8.dex */
public class d {
    public static w a(vi0.b bVar) throws IOException {
        if (bVar instanceof yj0.b) {
            yj0.b bVar2 = (yj0.b) bVar;
            return new w(e.b(bVar2.c()), bVar2.b());
        }
        if (bVar instanceof bk0.c) {
            bk0.c cVar = (bk0.c) bVar;
            return new w(new ii0.a(uj0.e.f90872r, new i(e.d(cVar.b()))), cVar.c());
        }
        if (bVar instanceof xj0.b) {
            return new w(new ii0.a(uj0.e.f90876v), ((xj0.b) bVar).b());
        }
        if (bVar instanceof v) {
            v vVar = (v) bVar;
            return new w(new ii0.a(uj0.e.f90877w, new j(vVar.c().d(), e.f(vVar.b()))), new o(vVar.d(), vVar.e()));
        }
        if (!(bVar instanceof q)) {
            throw new IOException("key parameters not recognized");
        }
        q qVar = (q) bVar;
        return new w(new ii0.a(uj0.e.F, new k(qVar.c().c(), qVar.c().d(), e.f(qVar.b()))), new m(qVar.d(), qVar.e()));
    }
}
