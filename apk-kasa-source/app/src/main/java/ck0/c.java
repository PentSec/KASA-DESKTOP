package ck0;

import ii0.w;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.m;
import org.bouncycastle.pqc.crypto.xmss.q;
import org.bouncycastle.pqc.crypto.xmss.t;
import org.bouncycastle.pqc.crypto.xmss.v;
import uj0.i;
import uj0.j;
import uj0.k;
import uj0.o;

/* JADX INFO: loaded from: classes8.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map f2057a;

    private static class b extends e {
        private b() {
            super();
        }

        @Override // ck0.c.e
        vi0.b a(w wVar, Object obj) throws IOException {
            return new xj0.b(wVar.j().p());
        }
    }

    /* JADX INFO: renamed from: ck0.c$c, reason: collision with other inner class name */
    private static class C0053c extends e {
        private C0053c() {
            super();
        }

        @Override // ck0.c.e
        vi0.b a(w wVar, Object obj) throws IOException {
            return new yj0.b(ck0.e.c(wVar.g()), wVar.j().q());
        }
    }

    private static class d extends e {
        private d() {
            super();
        }

        @Override // ck0.c.e
        vi0.b a(w wVar, Object obj) throws IOException {
            return new bk0.c(wVar.j().p(), ck0.e.e(i.g(wVar.g().j())));
        }
    }

    private static abstract class e {
        private e() {
        }

        abstract vi0.b a(w wVar, Object obj) throws IOException;
    }

    private static class f extends e {
        private f() {
            super();
        }

        @Override // ck0.c.e
        vi0.b a(w wVar, Object obj) throws IOException {
            j jVarH = j.h(wVar.g().j());
            m mVarG = jVarH.i().g();
            o oVarG = o.g(wVar.k());
            return new v.b(new t(jVarH.g(), ck0.e.a(mVarG))).f(oVarG.h()).g(oVarG.i()).e();
        }
    }

    private static class g extends e {
        private g() {
            super();
        }

        @Override // ck0.c.e
        vi0.b a(w wVar, Object obj) throws IOException {
            k kVarH = k.h(wVar.g().j());
            m mVarG = kVarH.j().g();
            o oVarG = o.g(wVar.k());
            return new q.b(new org.bouncycastle.pqc.crypto.xmss.o(kVarH.g(), kVarH.i(), ck0.e.a(mVarG))).f(oVarG.h()).g(oVarG.i()).e();
        }
    }

    static {
        HashMap map = new HashMap();
        f2057a = map;
        map.put(uj0.e.X, new C0053c());
        f2057a.put(uj0.e.Y, new C0053c());
        f2057a.put(uj0.e.Z, new C0053c());
        f2057a.put(uj0.e.f90854a0, new C0053c());
        f2057a.put(uj0.e.f90856b0, new C0053c());
        f2057a.put(uj0.e.f90872r, new d());
        f2057a.put(uj0.e.f90876v, new b());
        f2057a.put(uj0.e.f90877w, new f());
        f2057a.put(uj0.e.F, new g());
    }

    public static vi0.b a(w wVar) throws IOException {
        return b(wVar, null);
    }

    public static vi0.b b(w wVar, Object obj) throws IOException {
        ii0.a aVarG = wVar.g();
        e eVar = (e) f2057a.get(aVarG.g());
        if (eVar != null) {
            return eVar.a(wVar, obj);
        }
        throw new IOException("algorithm identifier in public key not recognised: " + aVarG.g());
    }
}
