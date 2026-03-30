package y4;

import com.jayway.jsonpath.JsonPathException;
import com.jayway.jsonpath.internal.filter.RelationalOperator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import w4.e;
import y4.g;

/* JADX INFO: compiled from: EvaluatorFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<RelationalOperator, y4.a> f93039a;

    /* JADX INFO: renamed from: y4.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EvaluatorFactory.java */
    private static class C0805b implements y4.a {
        private C0805b() {
        }

        @Override // y4.a
        public boolean a(y4.g gVar, y4.g gVar2, e.a aVar) {
            g.l lVarJ = gVar2.j();
            if (!gVar.x()) {
                return false;
            }
            y4.g gVarI = gVar.c().I(aVar);
            if (!gVarI.E()) {
                return true;
            }
            g.l lVarJ2 = gVarI.j();
            Iterator<y4.g> it = lVarJ.iterator();
            while (it.hasNext()) {
                if (!lVarJ2.I(it.next())) {
                    return false;
                }
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: EvaluatorFactory.java */
    private static class c implements y4.a {
        private c() {
        }

        @Override // y4.a
        public boolean a(y4.g gVar, y4.g gVar2, e.a aVar) {
            if (gVar.C() && gVar2.C()) {
                return gVar.i().I(gVar2.i().J());
            }
            if (!gVar.x()) {
                return false;
            }
            y4.g gVarI = gVar.c().I(aVar);
            if (gVarI.D()) {
                return false;
            }
            return gVarI.j().I(gVar2);
        }
    }

    /* JADX INFO: compiled from: EvaluatorFactory.java */
    private static class d implements y4.a {
        private d() {
        }

        @Override // y4.a
        public boolean a(y4.g gVar, y4.g gVar2, e.a aVar) {
            return gVar.C() ? gVar.i().isEmpty() == gVar2.a().I() : gVar.x() && gVar.c().M(aVar) == gVar2.a().I();
        }
    }

    /* JADX INFO: compiled from: EvaluatorFactory.java */
    private static class e implements y4.a {
        private e() {
        }

        @Override // y4.a
        public boolean a(y4.g gVar, y4.g gVar2, e.a aVar) {
            return (gVar.x() && gVar2.x()) ? gVar.c().J(gVar2.c(), aVar) : gVar.equals(gVar2);
        }
    }

    /* JADX INFO: compiled from: EvaluatorFactory.java */
    private static class f implements y4.a {
        private f() {
        }

        @Override // y4.a
        public boolean a(y4.g gVar, y4.g gVar2, e.a aVar) {
            if (gVar.u() || gVar2.u()) {
                return gVar.a().I() == gVar2.a().I();
            }
            throw new JsonPathException("Failed to evaluate exists expression");
        }
    }

    /* JADX INFO: compiled from: EvaluatorFactory.java */
    private static class g implements y4.a {
        private g() {
        }

        @Override // y4.a
        public boolean a(y4.g gVar, y4.g gVar2, e.a aVar) {
            return (gVar.y() && gVar2.y()) ? gVar.e().I().compareTo(gVar2.e().I()) >= 0 : gVar.C() && gVar2.C() && gVar.i().J().compareTo(gVar2.i().J()) >= 0;
        }
    }

    /* JADX INFO: compiled from: EvaluatorFactory.java */
    private static class h implements y4.a {
        private h() {
        }

        @Override // y4.a
        public boolean a(y4.g gVar, y4.g gVar2, e.a aVar) {
            return (gVar.y() && gVar2.y()) ? gVar.e().I().compareTo(gVar2.e().I()) > 0 : gVar.C() && gVar2.C() && gVar.i().J().compareTo(gVar2.i().J()) > 0;
        }
    }

    /* JADX INFO: compiled from: EvaluatorFactory.java */
    private static class i implements y4.a {
        private i() {
        }

        @Override // y4.a
        public boolean a(y4.g gVar, y4.g gVar2, e.a aVar) {
            g.l lVarJ;
            if (gVar2.x()) {
                y4.g gVarI = gVar2.c().I(aVar);
                if (gVarI.D()) {
                    return false;
                }
                lVarJ = gVarI.j();
            } else {
                lVarJ = gVar2.j();
            }
            return lVarJ.I(gVar);
        }
    }

    /* JADX INFO: compiled from: EvaluatorFactory.java */
    private static class j implements y4.a {
        private j() {
        }

        @Override // y4.a
        public boolean a(y4.g gVar, y4.g gVar2, e.a aVar) {
            return (gVar.y() && gVar2.y()) ? gVar.e().I().compareTo(gVar2.e().I()) <= 0 : gVar.C() && gVar2.C() && gVar.i().J().compareTo(gVar2.i().J()) <= 0;
        }
    }

    /* JADX INFO: compiled from: EvaluatorFactory.java */
    private static class k implements y4.a {
        private k() {
        }

        @Override // y4.a
        public boolean a(y4.g gVar, y4.g gVar2, e.a aVar) {
            return (gVar.y() && gVar2.y()) ? gVar.e().I().compareTo(gVar2.e().I()) < 0 : gVar.C() && gVar2.C() && gVar.i().J().compareTo(gVar2.i().J()) < 0;
        }
    }

    /* JADX INFO: compiled from: EvaluatorFactory.java */
    private static class l implements y4.a {
        private l() {
        }

        @Override // y4.a
        public boolean a(y4.g gVar, y4.g gVar2, e.a aVar) {
            return !((y4.a) b.f93039a.get(RelationalOperator.EQ)).a(gVar, gVar2, aVar);
        }
    }

    /* JADX INFO: compiled from: EvaluatorFactory.java */
    private static class m implements y4.a {
        private m() {
        }

        @Override // y4.a
        public boolean a(y4.g gVar, y4.g gVar2, e.a aVar) {
            return !((y4.a) b.f93039a.get(RelationalOperator.IN)).a(gVar, gVar2, aVar);
        }
    }

    /* JADX INFO: compiled from: EvaluatorFactory.java */
    private static class n implements y4.a {
        private n() {
        }

        @Override // y4.a
        public boolean a(y4.g gVar, y4.g gVar2, e.a aVar) {
            gVar2.h();
            throw null;
        }
    }

    /* JADX INFO: compiled from: EvaluatorFactory.java */
    private static class o implements y4.a {
        private o() {
        }

        private String b(y4.g gVar) {
            return (gVar.C() || gVar.y()) ? gVar.i().J() : gVar.u() ? gVar.a().toString() : "";
        }

        private boolean c(g.h hVar, String str) {
            return hVar.I().matcher(str).matches();
        }

        @Override // y4.a
        public boolean a(y4.g gVar, y4.g gVar2, e.a aVar) {
            if (gVar.B() ^ gVar2.B()) {
                return gVar.B() ? c(gVar.g(), b(gVar2)) : c(gVar2.g(), b(gVar));
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: EvaluatorFactory.java */
    private static class p implements y4.a {
        private p() {
        }

        @Override // y4.a
        public boolean a(y4.g gVar, y4.g gVar2, e.a aVar) {
            if (!gVar2.y()) {
                return false;
            }
            int iIntValue = gVar2.e().I().intValue();
            return gVar.C() ? gVar.i().K() == iIntValue : gVar.x() && gVar.c().O(aVar) == iIntValue;
        }
    }

    /* JADX INFO: compiled from: EvaluatorFactory.java */
    private static class q implements y4.a {
        private q() {
        }

        @Override // y4.a
        public boolean a(y4.g gVar, y4.g gVar2, e.a aVar) {
            return gVar2.b().I() == gVar.H(aVar);
        }
    }

    /* JADX INFO: compiled from: EvaluatorFactory.java */
    private static class r implements y4.a {
        private r() {
        }

        @Override // y4.a
        public boolean a(y4.g gVar, y4.g gVar2, e.a aVar) {
            if (gVar.getClass().equals(gVar2.getClass())) {
                return ((y4.a) b.f93039a.get(RelationalOperator.EQ)).a(gVar, gVar2, aVar);
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: EvaluatorFactory.java */
    private static class s implements y4.a {
        private s() {
        }

        @Override // y4.a
        public boolean a(y4.g gVar, y4.g gVar2, e.a aVar) {
            return !((y4.a) b.f93039a.get(RelationalOperator.TSEQ)).a(gVar, gVar2, aVar);
        }
    }

    static {
        HashMap map = new HashMap();
        f93039a = map;
        map.put(RelationalOperator.EXISTS, new f());
        map.put(RelationalOperator.NE, new l());
        map.put(RelationalOperator.TSNE, new s());
        map.put(RelationalOperator.EQ, new e());
        map.put(RelationalOperator.TSEQ, new r());
        map.put(RelationalOperator.LT, new k());
        map.put(RelationalOperator.LTE, new j());
        map.put(RelationalOperator.GT, new h());
        map.put(RelationalOperator.GTE, new g());
        map.put(RelationalOperator.REGEX, new o());
        map.put(RelationalOperator.SIZE, new p());
        map.put(RelationalOperator.EMPTY, new d());
        map.put(RelationalOperator.IN, new i());
        map.put(RelationalOperator.NIN, new m());
        map.put(RelationalOperator.ALL, new C0805b());
        map.put(RelationalOperator.CONTAINS, new c());
        map.put(RelationalOperator.MATCHES, new n());
        map.put(RelationalOperator.TYPE, new q());
    }

    public static y4.a b(RelationalOperator relationalOperator) {
        return f93039a.get(relationalOperator);
    }
}
